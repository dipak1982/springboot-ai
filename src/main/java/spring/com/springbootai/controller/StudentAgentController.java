package spring.com.springbootai.controller;

import org.springframework.web.bind.annotation.*;
import spring.com.springbootai.entity.Student;
import spring.com.springbootai.langchain4j.StudentAgent;
import spring.com.springbootai.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class StudentAgentController {
    private final StudentAgent studentAgent;
    private final StudentService service;

    public StudentAgentController(StudentAgent studentAgent, StudentService service) {
        this.studentAgent = studentAgent;
        this.service = service;
    }


    @PostMapping("/ask")
    public String ask(@RequestBody String question) {

        return studentAgent.answer(question);
    }

    @GetMapping("/students")
    public List<Student> getAll() {
        return service.all();
    }

}
