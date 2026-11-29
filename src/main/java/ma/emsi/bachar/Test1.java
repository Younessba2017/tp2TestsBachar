package ma.emsi.bachar;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
public class Test1 {
    public static void main(String[] args) {
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();

        String reponse = modele.chat("Bonjour, je m’appelle Youness Bachar.");
        System.out.println(reponse);

        reponse = modele.chat("Comment est-ce que je m’appelle ?");
        System.out.println(reponse);
    }
}
