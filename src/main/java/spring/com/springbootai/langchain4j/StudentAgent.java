package spring.com.springbootai.langchain4j;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT, chatModel = "openAiChatModel")
public interface StudentAgent {

    @SystemMessage("""
        You are a Student Management AI Agent.

        Your responsibilities:
        1. Retrieve student information.
        2. Answer questions about students.
        3. Use available Java tools.
        4. Never invent student information.
        5. Do not modify or delete student records.
        """)
    String answer(@UserMessage String question);
}
