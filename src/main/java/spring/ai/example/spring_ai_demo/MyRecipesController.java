package spring.ai.example.spring_ai_demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recipes/lookup")
public class MyRecipesController {
    private final ChatClient chatClient;

    public MyRecipesController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/suggest-recipe")
    public String suggestRecipe(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            Suggest a type of recipe for dinner. +
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "Suggest a low salt recipe for a dinner for two people") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/curry-recipe")
    public String curryRecipe(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            Suggest a low salt and low fat curry recipe dinner for two people. +
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "and with a creamy sauce.") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }

}
