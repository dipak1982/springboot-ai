package spring.com.springbootai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.ai.openai.api-key=test-api-key")
class SpringbootAiApplicationTests {

    @Test
    void contextLoads() {
    }

}
