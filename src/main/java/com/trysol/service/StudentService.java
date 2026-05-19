package com.trysol.service;

import com.trysol.entity.Student;

import java.util.List;

public interface StudentService {
    public Student createStudent(Student student);
    List<Student>getAllStudents();
    Student updateStudent(String id,Student student);
    void deleteStudent(String id);
    public Student getById(String id);

}
