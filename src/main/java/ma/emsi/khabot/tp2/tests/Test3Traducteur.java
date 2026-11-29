package ma.emsi.khabot.tp2.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {
    public static void main(String[] args) {
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();
        PromptTemplate template = PromptTemplate.from("Traduis le texte suivant en anglais : {{texte}}");
        Prompt prompt = template.apply(Map.of("texte", "Je prépare mon voyage à Rabat."));
        System.out.println("Prompt : " + prompt.text());
        System.out.println("Traduction : " + model.chat(prompt.text()));

        PromptTemplate templateDeuxParametres = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}");
        Prompt promptDeuxParametres = templateDeuxParametres.apply(
                Map.of("langue", "espagnol", "texte", "Le train part demain matin."));
        System.out.println("Prompt : " + promptDeuxParametres.text());
        System.out.println("Traduction : " + model.chat(promptDeuxParametres.text()));
    }
}
