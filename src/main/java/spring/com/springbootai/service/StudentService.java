package spring.com.springbootai.service;

import spring.com.springbootai.entity.Student;

import java.util.List;

public interface StudentService {
    Student create(Student student);

    List<Student> all();

    Student get(Long id);

    Student update(Long id, Student student);

    void delete(Long id);
}
