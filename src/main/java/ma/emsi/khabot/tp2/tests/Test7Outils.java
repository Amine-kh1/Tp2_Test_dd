package ma.emsi.khabot.tp2.tests;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import ma.emsi.khabot.tp2.outil.meteo.MeteoTool;

import java.util.Scanner;

public class Test7Outils {
    public static void main(String[] args) {
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .logRequests(true)
                .logResponses(true)
                .build();
        AssistantMeteo assistant = AiServices.builder(AssistantMeteo.class)
                .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(20))
                .tools(new MeteoTool())
                .build();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Question (fin pour quitter) : ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String question = scanner.nextLine();
                if (question.equalsIgnoreCase("fin")) {
                    break;
                }
                System.out.println("Réponse : " + assistant.chat(question));
            }
        }
    }
}
