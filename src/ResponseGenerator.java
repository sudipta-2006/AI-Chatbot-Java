public class ResponseGenerator {

    // ---------------------------------------
    // GENERATE RESPONSE
    // ---------------------------------------

    public static String generateResponse(String intent) {

        // Get the response from the knowledge base
        String response = KnowledgeBase.getResponse(intent);

        // Safety fallback
        if (response == null || response.isEmpty()) {

            return KnowledgeBase.getResponse("unknown");
        }

        return response;
    }
}