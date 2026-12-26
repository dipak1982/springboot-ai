package spring.com.springbootai.service;

import org.springframework.stereotype.Service;
import spring.com.springbootai.entity.Student;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{
    @Override
    public Student create(Student student) {
        return null;
    }

    @Override
    public List<Student> all() {
        return List.of();
    }

    @Override
    public Student get(Long id) {
        return null;
    }

    @Override
    public Student update(Long id, Student student) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
