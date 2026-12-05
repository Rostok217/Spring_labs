package com.example.spring2.repository;
import com.example.spring2.model.Student;
import org.springframework.jdbc.core.*;
import org.springframework.jdbc.support.*;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public class JdbcTemplateStudentRepository implements StudentRepository {
 private final JdbcTemplate jdbc;
 private final RowMapper<Student> mapper=(rs,i)->new Student(rs.getLong("id"),rs.getString("first_name"),rs.getString("last_name"),rs.getLong("group_id"));
 public JdbcTemplateStudentRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 public Long create(Student s){
  KeyHolder key=new GeneratedKeyHolder();
  jdbc.update(c->{var ps=c.prepareStatement("INSERT INTO student(first_name,last_name,group_id) VALUES (?,?,?)",new String[]{"ID"});
    ps.setString(1,s.getFirstName());ps.setString(2,s.getLastName());ps.setLong(3,s.getGroupId());return ps;},key);
  return Objects.requireNonNull(key.getKey()).longValue();
 }
 public Optional<Student> findById(Long id){return jdbc.query("SELECT * FROM student WHERE id=?",mapper,id).stream().findFirst();}
 public List<Student> findAll(){return jdbc.query("SELECT * FROM student ORDER BY id",mapper);}
 public List<Student> findByLastName(String name){return jdbc.query("SELECT * FROM student WHERE LOCATE(LOWER(?),LOWER(last_name))>0 ORDER BY id",mapper,name);}
 public List<Student> findByGroupId(Long groupId){return jdbc.query("SELECT * FROM student WHERE group_id=? ORDER BY id",mapper,groupId);}
 public void update(Student s){jdbc.update("UPDATE student SET first_name=?,last_name=?,group_id=? WHERE id=?",s.getFirstName(),s.getLastName(),s.getGroupId(),s.getId());}
 public void deleteById(Long id){jdbc.update("DELETE FROM student WHERE id=?",id);}
 public void deleteByGroupId(Long groupId){jdbc.update("DELETE FROM student WHERE group_id=?",groupId);}
}
