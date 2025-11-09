package guigomarconi.com.example.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteAiController {

    private final ChatClient chatClient;

    //initial constructor
    public TesteAiController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/teste/pergunta")
    public String generateAnswer(
            @RequestParam (defaultValue = "Me conte uma piada sobre quem joga agachado em jogo de tiro (fps)!") String prompt){

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
