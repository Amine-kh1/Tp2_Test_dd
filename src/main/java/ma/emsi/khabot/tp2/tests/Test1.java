package ma.emsi.khabot.tp2.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {
    public static void main(String[] args) {
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        String[] questions = {
                "Quelle est la capitale du Maroc ?",
                "Quelle heure est-il actuellement à Rabat ?",
                "Bonjour, je m'appelle Khabot.",
                "Quel est mon nom ?"
        };
        for (String question : questions) {
            System.out.println("Question : " + question);
            System.out.println("Réponse : " + model.chat(question));
        }
    }
}
