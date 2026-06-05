package spring.ai.example.spring_ai_demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes/suggester")
public class RecipeSuggesterController {
    private final ChatClient chatClient;

    public RecipeSuggesterController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/best-list")
    public List<Recipie> suggestBestListOfRecipesFromIngredient(
            @RequestParam(
                    name = "ingredient",
                    defaultValue = "shrimp") String ingredient) {
        final var message = """
                Please suggest me the best 10 dishes containing the ingredient {ingredient}.
                Include the dish name, country of origin and the number of calories in that dish.
                If someone asks about something else, just say I don't know,
                {format}
                """;

        final var parameterizedTypeReference= new ParameterizedTypeReference<List<Recipie>>(){};
        final var beanOutputConverter = new BeanOutputConverter<>(parameterizedTypeReference);

        final var promptTemplate = new PromptTemplate(
                message,
                Map.of("ingredient", ingredient,
                        "format", beanOutputConverter.getFormat()));


        final var response = this.chatClient
                .prompt(promptTemplate.create())
                .call()
                .content();
        return beanOutputConverter.convert(response);
    }

    @GetMapping("/best")
    public Recipie suggestBestRecipeFromIngredient(
            @RequestParam(
                    name = "ingredient",
                    defaultValue = "shrimp") String ingredient) {
        final var message = """
                Please suggest me the best dishes containing the ingredient {ingredient}.
                Include the dish name, country of origin and the number of calories in that dish.
                If someone asks about something else, just say I don't know,
                {format}
                """;

        final var beanOutputConverter = new BeanOutputConverter<>(Recipie.class);

        final var promptTemplate = new PromptTemplate(
                message,
                Map.of("ingredient", ingredient,
                        "format", beanOutputConverter.getFormat()));


        final var response = this.chatClient
                .prompt(promptTemplate.create())
                .call()
                .content();
        return beanOutputConverter.convert(response);
    }

    @GetMapping("/country")
    public Map<String, Object> suggestRecipeFromIngredientByCountry(
            @RequestParam(
                    name = "ingredient",
                    defaultValue = "shrimp") String ingredient) {
        final var message = """
                Please suggest me the best dishes containing the ingredient {ingredient}.
                Include the country of origin as a key and the dish name as a value.
                If someone asks about something else, just say I don't know,
                {format}
                """;

        final var mapOutputConverter = new MapOutputConverter();

        final var promptTemplate = new PromptTemplate(
                message,
                Map.of("ingredient", ingredient,
                        "format", mapOutputConverter.getFormat()));

        final var response = this.chatClient
                .prompt(promptTemplate.create())
                .call()
                .content();

        return mapOutputConverter.convert(response);
    }

    @GetMapping
    public List<String> suggestRecipeFromIngredient(
            @RequestParam(
                    name = "ingredient",
                    defaultValue = "shrimp") String ingredient) {

        final var message = """
                Please suggest me the best 10 dishes containing the ingredient {ingredient} 
                If someone asks about something else, just say I don't know, 
                {format}
                """;

        final var listOutputConverter = new ListOutputConverter(new DefaultConversionService());

        final var promptTemplate = new PromptTemplate(
                message,
                Map.of("ingredient", ingredient,
                        "format", listOutputConverter.getFormat()));

        final var response = this.chatClient
                .prompt(promptTemplate.create())
                .call()
                .content();

        return listOutputConverter.convert(response);
    }

    public record Recipie(String name, String country, int calories){}
}
