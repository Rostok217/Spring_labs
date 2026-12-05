package com.example.spring2.service;
import com.example.spring2.model.Student;
import java.util.List;
public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    List<Student> searchByLastName(String lastName);
    List<Student> searchByGroupId(Long groupId);
    Student saveStudent(Student student);
    void deleteStudent(Long id);
    void deleteStudentsByGroupId(Long groupId);
    List<Student> createBatch(List<Student> students);
}
