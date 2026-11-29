package ma.emsi.khabot.tp2.tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
// import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel.TaskTypeEnum;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Test4Embeddings {

    public static void main(String[] args) {
        String llmKey = System.getenv("GEMINI_KEY");
        if (llmKey == null) {
            System.out.println("La variable d'environnement GEMINI_KEY n'est pas définie.");
            return;
        }

        EmbeddingModel model = GoogleGenAiEmbeddingModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-embedding-001")
                .taskType(TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(60))
                .build();

        // Modèle local du début de l'exercice, avant l'ajout de easy-rag.
        // model = new BgeSmallEnV15EmbeddingModel();

        String[][] couples = {
                {"Le train arrive à la gare.", "Le train entre en gare."},
                {"La porte est ouverte.", "La porte est fermée."},
                {"Je prépare un café.", "La planète Mars possède deux lunes."},
                {"Les étudiants révisent leur examen.", "Les élèves préparent leur contrôle."},
                {"Il pleut beaucoup aujourd'hui.", "Je dois prendre un parapluie."},
                {"Le médecin soigne un patient.", "Le développeur corrige son programme."}
        };

        List<TextSegment> segments = new ArrayList<>();
        for (String[] couple : couples) {
            segments.add(TextSegment.from(couple[0]));
            segments.add(TextSegment.from(couple[1]));
        }
        List<Embedding> embeddings = model.embedAll(segments).content();

        System.out.println("Modèle : " + model.getClass().getSimpleName());
        for (int i = 0; i < couples.length; i++) {
            double similarite = CosineSimilarity.between(embeddings.get(2 * i), embeddings.get(2 * i + 1));
            System.out.println("Phrase 1 : " + couples[i][0]);
            System.out.println("Phrase 2 : " + couples[i][1]);
            System.out.printf("Similarité : %.6f%n%n", similarite);
        }
    }
}
