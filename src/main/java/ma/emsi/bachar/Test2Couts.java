package ma.emsi.bachar;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
public class Test2Couts {
    public static void main(String[] args) {
        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();
        ChatResponse reponse = modele.chat(UserMessage.from("Je dois partir dans 2 jours à Paris, j'y resterai 3 jours. Est-ce que je dois mettre un parapluie dans mes valises ?"));

        int tokensEntree = reponse.tokenUsage().inputTokenCount();
        int tokensSortie = reponse.tokenUsage().outputTokenCount();

        System.out.println(reponse.aiMessage().text());
        System.out.println("Tokens d'entrée : " + tokensEntree);
        System.out.println("Tokens de sortie : " + tokensSortie);
        double cout = (tokensEntree * 0.30 + tokensSortie * 2.50) / 1_000_000;
        long nombreRequetes = (long) Math.ceil(1.0 / cout);

        System.out.printf("Coût de la requête : %.8f $%n", cout);
        System.out.println("Nombre de requêtes pour atteindre 1 $ : " + nombreRequetes);

    }
}
