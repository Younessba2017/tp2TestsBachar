package ma.emsi.bachar;

// import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import java.time.Duration;
public class Test4Embeddings {
    public static void main(String[] args) {
        // var modele = new BgeSmallEnV15EmbeddingModel();
        var modele = GoogleGenAiEmbeddingModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(10))
                .build();
        var embedding1 = modele.embed("I live in Rabat.").content();
        var embedding2 = modele.embed("My home is in Rabat.").content();

        double score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du premier couple : " + score);
        embedding1 = modele.embed("The door is open.").content();
        embedding2 = modele.embed("The door is closed.").content();

        score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du deuxième couple : " + score);
        embedding1 = modele.embed("The door is open.").content();
        embedding2 = modele.embed("Whales feed on krill.").content();

        score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du troisième couple : " + score);
        embedding1 = modele.embed("The train leaves at noon.").content();
        embedding2 = modele.embed("The train leaves at noon.").content();

        score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du quatrième couple : " + score);
        embedding1 = modele.embed("The train leaves at noon.").content();
        embedding2 = modele.embed("The train leaves at midnight.").content();

        score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du cinquième couple : " + score);
        embedding1 = modele.embed("The dog chases the cat.").content();
        embedding2 = modele.embed("The cat chases the dog.").content();

        score = CosineSimilarity.between(embedding1, embedding2);
        System.out.println("Similarité du sixième couple : " + score);

    }
}
