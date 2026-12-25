package spring.com.springbootai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.com.springbootai.entity.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByStudentNameIgnoreCase(String studentName);
}