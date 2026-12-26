package spring.com.springbootai.langchai4jconfiguration;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import spring.com.springbootai.langchain4j.StudentAgent;
import spring.com.springbootai.langchain4j.StudentTools;

@Configuration
public class LangChain4jConfig {
    @Bean
    public StudentAgent studentAgent(
            StudentTools studentTools,
            @Value("${langchain4j.open-ai.chat-model.api-key}")
            String apiKey,
            @Value("${langchain4j.open-ai.chat-model.model-name}")
            String modelName) {

        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(0.0)
                .maxCompletionTokens(300)
                .build();

        return AiServices.builder(StudentAgent.class)
                .chatModel(model)
                .tools(studentTools)
                .build();
    }
}
