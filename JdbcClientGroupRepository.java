package com.example.spring2.repository;
import com.example.spring2.model.Group;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.*;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public class JdbcClientGroupRepository implements GroupRepository {
 private final JdbcClient jdbc;
 private final RowMapper<Group> mapper=(rs,i)->new Group(rs.getLong("id"),rs.getString("name"));
 public JdbcClientGroupRepository(JdbcClient jdbc){this.jdbc=jdbc;}
 public Long create(Group g){
  KeyHolder key=new GeneratedKeyHolder();
  jdbc.sql("INSERT INTO study_group(name) VALUES (:name)").param("name",g.getName()).update(key,"ID");
  return Objects.requireNonNull(key.getKey()).longValue();
 }
 public Optional<Group> findById(Long id){return jdbc.sql("SELECT * FROM study_group WHERE id=:id").param("id",id).query(mapper).optional();}
 public List<Group> findAll(){return jdbc.sql("SELECT * FROM study_group ORDER BY id").query(mapper).list();}
 public List<Group> findByNameContainingIgnoreCase(String name){return jdbc.sql("SELECT * FROM study_group WHERE LOCATE(LOWER(:name),LOWER(name))>0 ORDER BY id").param("name",name).query(mapper).list();}
 public void update(Group g){jdbc.sql("UPDATE study_group SET name=:name WHERE id=:id").param("name",g.getName()).param("id",g.getId()).update();}
 public void deleteById(Long id){jdbc.sql("DELETE FROM study_group WHERE id=:id").param("id",id).update();}
}
