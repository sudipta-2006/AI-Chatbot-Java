import java.util.Scanner;

public class Chatbot {

    // ---------------------------------------
    // GET CHATBOT RESPONSE
    // ---------------------------------------

    public static String getResponse(String input) {

        // Detect user's intent
        String intent = NLPProcessor.detectIntent(input);

        // Generate response
        return ResponseGenerator.generateResponse(intent);
    }

    // ---------------------------------------
    // MAIN METHOD
    // ---------------------------------------

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("             🤖 AI JAVA CHATBOT");
        System.out.println("==============================================");

        System.out.println(
                "Hello! I am your AI chatbot.");

        System.out.println(
                "Ask me about Java, Python, AI, NLP, DBMS, DSA or OS.");

        System.out.println(
                "Type 'bye' to exit.");

        System.out.println(
                "==============================================");

        System.out.println();

        while (true) {

            System.out.print("You: ");

            String input = scanner.nextLine();

            // Detect intent
            String intent = NLPProcessor.detectIntent(input);

            // Generate response
            String response = ResponseGenerator.generateResponse(intent);

            // Display response
            System.out.println(
                    "Bot: " + response);

            System.out.println();

            // Exit chatbot
            if (intent.equals("goodbye")) {

                break;
            }
        }

        scanner.close();

        System.out.println(
                "Chatbot closed.");
    }
}