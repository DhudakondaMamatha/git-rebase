package com.trysol.serviceimpl;

import com.trysol.entity.Student;
import com.trysol.handler.exception.StudentException;
import com.trysol.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class StudentServiceImpl implements StudentService {
    List<Student>students=new ArrayList<>();
    @Override
    public Student createStudent(Student student) {
        student.setId(UUID.randomUUID().toString());
        students.add(student);
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public Student updateStudent(String id, Student student) {
        for (Student existingstudent:students){
            if (existingstudent.getId().equals(id)){
                existingstudent.setName(student.getName());
                existingstudent.setAddress(student.getAddress());
                return existingstudent;
            }
        }
        throw new RuntimeException("student not found by id"+id);

    }

    @Override
    public void deleteStudent(String id) {
        students.removeIf(a->a.getId().equals(id));
    }

    @Override
    public Student getById(String id) {
        return students.stream()
                .filter(x->x.getId().equals(id))
                .findFirst()
                .orElseThrow(()->new StudentException("student id is not found"));
    }

    {

        Student student1=new Student(UUID.randomUUID().toString(),"pavan","hyd");
        Student student2=new Student(UUID.randomUUID().toString(),"raj","srpt");
        students.add(student1);
        students.add(student2);
    }
}
