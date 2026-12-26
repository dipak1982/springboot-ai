package spring.com.springbootai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentName;

    private Integer age;

    private String course;

    private String email;

    public Student() {
    }

    public Student(String studentName,
                   Integer age,
                   String course,
                   String email) {
        this.studentName = studentName;
        this.age = age;
        this.course = course;
        this.email = email;
    }

    public String getName() {
        return studentName;
    }

}
