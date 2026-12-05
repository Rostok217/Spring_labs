package com.example.spring2.service;
import com.example.spring2.model.Group;
import java.util.List;
public interface GroupService {
    List<Group> getAllGroups();
    Group getGroupById(Long id);
    Group saveGroup(Group group);
    void deleteGroup(Long id);
    List<Group> searchByName(String name);
}
