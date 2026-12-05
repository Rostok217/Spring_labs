package com.example.spring2.repository;
import com.example.spring2.model.Group;
import java.util.*;
public interface GroupRepository {
 Long create(Group g);
 Optional<Group> findById(Long id);
 List<Group> findAll();
 List<Group> findByNameContainingIgnoreCase(String name);
 void update(Group g);
 void deleteById(Long id);
 default Group save(Group g){
  if(g.getId()==null)g.setId(create(g));else update(g);
  return g;
 }
}
