package ma.emsi.bachar;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import java.util.Map;
public class Test3Traducteur {
    public static void main(String[] args) {
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash")
                .temperature(0.7)
                .build();
        PromptTemplate traduction = PromptTemplate.from("Traduis en anglais : {{it}}");
        Prompt prompt = traduction.apply("Je suis étudiant à Rabat.");
        System.out.println(modele.chat(prompt.text()));
        PromptTemplate traduction2 = PromptTemplate.from("Traduis en {{langue}} : {{texte}}");
        Prompt prompt2 = traduction2.apply(Map.of(
                "langue", "espagnol",
                "texte", "Je suis étudiant à Rabat."
        ));
        System.out.println(modele.chat(prompt2.text()));
    }
}
