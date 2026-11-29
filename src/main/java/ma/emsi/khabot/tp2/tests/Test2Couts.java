package ma.emsi.khabot.tp2.tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {
    public static void main(String[] args) {
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();
        String question = "Quelle est la capitale du Maroc ?";
        ChatResponse response = model.chat(UserMessage.from(question));
        TokenUsage usage = response.tokenUsage();
        // Tarifs par million de tokens indiqués dans la page de coûts du TP.
        double cout = (usage.inputTokenCount() * 0.30 + usage.outputTokenCount() * 2.50) / 1_000_000;
        System.out.println("Question : " + question);
        System.out.println("Réponse : " + response.aiMessage().text());
        System.out.println("Tokens en entrée : " + usage.inputTokenCount());
        System.out.println("Tokens en sortie : " + usage.outputTokenCount());
        System.out.println("Coût théorique en dollars : " + cout);
        System.out.println("Nombre de requêtes similaires pour atteindre 1 dollar : " + (long) Math.ceil(1 / cout));
    }
}
