public class NLPProcessor {

    // ---------------------------------------
    // TEXT PREPROCESSING
    // ---------------------------------------

    public static String preprocess(String input) {

        input = input.toLowerCase();

        input = input.replaceAll(
                "[^a-zA-Z0-9\\s]",
                "");

        input = input.trim().replaceAll(
                "\\s+",
                " ");

        return input;
    }

    // ---------------------------------------
    // INTENT DETECTION
    // ---------------------------------------

    public static String detectIntent(String input) {

        input = preprocess(input);

        // Empty input
        if (input.isEmpty()) {
            return "unknown";
        }

        // ---------------------------------------
        // GREETING
        // ---------------------------------------

        if (containsAny(
                input,
                "hello",
                "hi",
                "hey",
                "good morning",
                "good afternoon",
                "good evening")) {

            return "greeting";
        }

        // ---------------------------------------
        // HOW ARE YOU
        // ---------------------------------------

        if (containsAny(
                input,
                "how are you",
                "how are you doing",
                "how do you feel")) {

            return "how_are_you";
        }

        // ---------------------------------------
        // HELP
        // ---------------------------------------

        if (containsAny(
                input,
                "help",
                "what can you do",
                "what do you know",
                "commands")) {

            return "help";
        }

        // ---------------------------------------
        // ABOUT CHATBOT
        // ---------------------------------------

        if (containsAny(
                input,
                "who are you",
                "what are you",
                "about yourself",
                "your name")) {

            return "about";
        }

        // ---------------------------------------
        // JAVA
        // ---------------------------------------

        if (containsAny(
                input,
                "java",
                "jdk",
                "jvm",
                "jre")) {

            return "java";
        }

        // ---------------------------------------
        // OOP
        // ---------------------------------------

        if (containsAny(
                input,
                "oops",
                "oop",
                "object oriented programming",
                "object oriented")) {

            return "oop";
        }

        // ---------------------------------------
        // PYTHON
        // ---------------------------------------

        if (containsAny(
                input,
                "python")) {

            return "python";
        }

        // ---------------------------------------
        // ARTIFICIAL INTELLIGENCE
        // ---------------------------------------

        if (containsAny(
                input,
                "artificial intelligence",
                "machine intelligence",
                "what is ai",
                "ai")) {

            return "ai";
        }

        // ---------------------------------------
        // MACHINE LEARNING
        // ---------------------------------------

        if (containsAny(
                input,
                "machine learning",
                "ml")) {

            return "machine_learning";
        }

        // ---------------------------------------
        // NATURAL LANGUAGE PROCESSING
        // ---------------------------------------

        if (containsAny(
                input,
                "natural language processing",
                "nlp",
                "language processing")) {

            return "nlp";
        }

        // ---------------------------------------
        // DATABASE / DBMS
        // ---------------------------------------

        if (containsAny(
                input,
                "dbms",
                "database",
                "database management system",
                "sql")) {

            return "dbms";
        }

        // ---------------------------------------
        // DSA
        // ---------------------------------------

        if (containsAny(
                input,
                "dsa",
                "data structure",
                "data structures",
                "algorithm",
                "algorithms")) {

            return "dsa";
        }

        // ---------------------------------------
        // OPERATING SYSTEM
        // ---------------------------------------

        if (containsAny(
                input,
                "operating system",
                "os")) {

            return "os";
        }

        // ---------------------------------------
        // WEB DEVELOPMENT
        // ---------------------------------------

        if (containsAny(
                input,
                "web development",
                "website",
                "html",
                "css",
                "javascript")) {

            return "web_development";
        }

        // ---------------------------------------
        // THANKS
        // ---------------------------------------

        if (containsAny(
                input,
                "thank you",
                "thanks",
                "thank",
                "appreciate it")) {

            return "thanks";
        }

        // ---------------------------------------
        // GOODBYE
        // ---------------------------------------

        if (containsAny(
                input,
                "bye",
                "goodbye",
                "see you",
                "exit",
                "quit")) {

            return "goodbye";
        }

        // ---------------------------------------
        // UNKNOWN
        // ---------------------------------------

        return "unknown";
    }

    // ---------------------------------------
    // KEYWORD MATCHING
    // ---------------------------------------

    private static boolean containsAny(
            String input,
            String... keywords) {

        for (String keyword : keywords) {

            if (input.contains(keyword)) {
                return true;
            }
        }

        return false;
    }
}