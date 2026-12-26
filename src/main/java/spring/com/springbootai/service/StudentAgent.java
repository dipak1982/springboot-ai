package spring.com.springbootai.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface StudentAgent {
    @SystemMessage("""
        You are an Enterprise Student Management AI Agent.

        Responsibilities:
        1. Retrieve student information.
        2. Answer questions about student courses.
        3. Use registered Java tools for factual information.
        4. Never invent student details.
        5. Never modify or delete student records.
        """)

    String chat(@UserMessage String message);
}
