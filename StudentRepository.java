package com.example.spring2.repository;
import com.example.spring2.model.Student;
import java.util.*;
public interface StudentRepository {
 Long create(Student s);
 Optional<Student> findById(Long id);
 List<Student> findAll();
 List<Student> findByLastName(String name);
 List<Student> findByGroupId(Long groupId);
 void update(Student s);
 void deleteById(Long id);
 void deleteByGroupId(Long groupId);
 default Student save(Student s) {
   if (s.getId()==null) s.setId(create(s)); else update(s);
   return s;
 }
}
