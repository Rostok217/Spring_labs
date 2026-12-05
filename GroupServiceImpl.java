package com.example.spring2.service;

import com.example.spring2.model.Group;
import com.example.spring2.repository.GroupRepository;
import com.example.spring2.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.spring2.api.NotFoundException;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final StudentRepository studentRepository;

    // Ін'єкція залежностей через конструктор
    public GroupServiceImpl(GroupRepository groupRepository,
                        StudentRepository studentRepository) {
        this.groupRepository = groupRepository;
        this.studentRepository = studentRepository;
    }

    // Отримання всіх навчальних груп
    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public List<Group> searchByName(String name) {
        return groupRepository.findByNameContainingIgnoreCase(name);
    }

    // Пошук групи за ID
    public Group getGroupById(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Групу не знайдено"));
    }

    // Створення або редагування групи
    @Transactional
    public Group saveGroup(Group group) {

        if (group.getName() == null ||
                group.getName().isBlank() || group.getName().length()>100) {
            throw new IllegalArgumentException(
                    "Назва групи не може бути порожньою");
        }

        if (group.getId() != null) getGroupById(group.getId());
        return groupRepository.save(group);
    }

    // Видалення групи та всіх її студентів
    @Transactional
    public void deleteGroup(Long id) {

        // Перевіряємо, чи існує група
        getGroupById(id);

        // Видаляємо студентів цієї групи
        studentRepository.deleteByGroupId(id);

        // Видаляємо саму групу
        groupRepository.deleteById(id);
    }
}
