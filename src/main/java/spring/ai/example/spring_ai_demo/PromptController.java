package spring.ai.example.spring_ai_demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prompt/thought")
public class PromptController {
    private final ChatClient chatClient;

    public PromptController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/plan")
    public String suggestPlanDecision(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            You are planning a school fundraising event. +
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "Follow this structure:\n" +
                            "\n" +
                            "List three different types of events (label them A, B, C).\n" +
                            "\n" +
                            "For each event, list:\n" +
                            "    a. Key benefits\n" +
                            "    b. Likely challenges\n" +
                            "    c. What resources would be needed\n" +
                            "\n" +
                            "Compare the three events and choose the most feasible one. Explain why it is better than the others.\n") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/personal")
    public String suggestPersonalDecision(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            You are helping a family of four plan healthy meals for the week on a tight budget. +
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "Follow this structure:\n" +
                            "\n" +
                            "Propose three different meal plan strategies (label them A, B, C). For example:\n" +
                            "    - A: Vegetarian-heavy meals\n" +
                            "    - B: Mix of bulk grains and frozen foods\n" +
                            "    - C: One-pot meals to reduce prep\n" +
                            "\n" +
                            "For each strategy, list:\n" +
                            "    a. Estimated cost per day\n" +
                            "    b. Nutritional strengths\n" +
                            "    c. Convenience level (prep time, cleanup)\n" +
                            "\n" +
                            "Compare the three strategies and choose the best one. Explain why it's the most practical based on cost, nutrition, and convenience.") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/twist")
    public String suggestTwistDecision(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            You're writing a mystery short story and want to include a compelling twist at the end that surprises the reader but still makes logical sense.. +
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "Follow this structure:\n" +
                            "\n" +
                            "The story is about a detective investigating a missing person in a small town. The tone is mostly realistic.  Suggest three distinct ideas for plot twists (label them A, B, C) involving:\n" +
                            "- A: Deception\n" +
                            "- B: Misdirection\n" +
                            "- C: Hidden Motives\n" +
                            "\n" +
                            "Explore each idea of a twist and list\n" +
                            "a. Impact on reader\n" +
                            "b. How well it aligns with the rest of story\n" +
                            "c. Thematic contribution\n" +
                            "d. Originality\n" +
                            "e. How effective it can be set up through foreshadowing\n" +
                            "\n" +
                            "Compare three ideas based on strengths and overal fit with the story.  Select the most effective twist with a clear justification of why it enhances the story’s impact.") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/company")
    public String suggestCompanyDecision(
            @RequestParam(
                    name = "systemMessage",
                    defaultValue = """
                            You're trying to understand why customers are not satisfied with the services provided by a company and need a plan to to improve customer satisfaction.+
                            "
                           If someone asks about something else, just say I don't know""")
            String systemMessage,
            @RequestParam(
                    name = "message",
                    defaultValue = "Follow this structure:\n" +
                            "\n" +
                            "Evaluate the following three likely causes (label them A, B, C)\n" +
                            "- A: Delays answering customer queries or not knowing answers.\n" +
                            "- B: Product bugs, too many? or slow to fix\n" +
                            "- C: Unclear policies\n" +
                            "\n" +
                            "For each cause\n" +
                            "a. Outline  Supporting data to look for\n" +
                            "b. Impact on users\n" +
                            "c. Potential fix\n" +
                            "\n" +
                            "Compare the three causes and identify the root cause that would not satisfy customers and recommend how to improve customer satisfaction.") String message) {
        return this.chatClient
                .prompt()
                .system(c -> c.text(systemMessage))
                .user(message)
                .call()
                .content();
    }
}
