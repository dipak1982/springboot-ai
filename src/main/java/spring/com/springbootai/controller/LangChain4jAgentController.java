package spring.com.springbootai.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.com.springbootai.service.StudentAgent;

@RestController
@RequestMapping("/api/agent")
public class LangChain4jAgentController {
    private final StudentAgent studentAgent;

    public LangChain4jAgentController(StudentAgent studentAgent) {
        this.studentAgent = studentAgent;
    }

    public record AgentRequest(String message) {}

    public record AgentResponse(String response) {}

    @PostMapping("/chat")
    public AgentResponse chat(
            @RequestBody AgentRequest request) {

        String result = studentAgent.chat(request.message());

        return new AgentResponse(result);
    }

}
