package spring.com.springbootai.langchain4j;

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

    @Tool("Get student details using student ID")
    public String getStudent(Long studentId) {

        Student student = studentService.get(studentId);

        return "Student Name: " + student.getName()
                + ", Course: " + student.getCourse();
    }

    @Tool("Get total number of students")
    public String getStudentCount() {

        return "Total Students: "
                + studentService.all().size();
    }
}
