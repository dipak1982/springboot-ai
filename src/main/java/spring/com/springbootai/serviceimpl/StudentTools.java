package spring.com.springbootai.serviceimpl;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;
import spring.com.springbootai.entity.Student;
import spring.com.springbootai.service.StudentService;

@Component
public class StudentTools {
    private final StudentService studentService;

    public StudentTools(StudentService studentService) {
        this.studentService = studentService;
    }

    @Tool("Find student information using student ID")
    public String findStudent(Long studentId) {

        Student student = studentService.get(studentId);

        return "Student ID: " + student.getId()
                + ", Name: " + student.getName()
                + ", Course: " + student.getCourse();
    }

    @Tool("Count total registered students")
    public String countStudents() {

        return "Total students: "
                + studentService.all().size();
    }
}
