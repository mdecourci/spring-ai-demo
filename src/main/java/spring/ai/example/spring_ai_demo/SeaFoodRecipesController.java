package spring.ai.example.spring_ai_demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recipes/sea-food")
public class SeaFoodRecipesController {
    private final ChatClient chatClient;

    public SeaFoodRecipesController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/suggest-recipe")
    public String suggestSeaFoodRecipe(
            @RequestParam(
                    name = "message",
                    defaultValue = "Suggest a recipe for dinner") String message) {
        final var systemMessage = """
                Suggest sea food recipe.
                If someone asks about something else, just say I don't know
                """;
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }
}
