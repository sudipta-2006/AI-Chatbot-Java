import java.util.HashMap;
import java.util.Map;

public class KnowledgeBase {

        private static final Map<String, String> responses = new HashMap<>();

        // ---------------------------------------
        // KNOWLEDGE BASE
        // ---------------------------------------

        static {

                // -----------------------------------
                // GREETING
                // -----------------------------------

                responses.put(
                                "greeting",
                                "Hello! 👋 How can I help you today?");

                // -----------------------------------
                // HOW ARE YOU
                // -----------------------------------

                responses.put(
                                "how_are_you",
                                "I'm doing great! 🤖 Thanks for asking. "
                                                + "I'm ready to help you.");

                // -----------------------------------
                // HELP
                // -----------------------------------

                responses.put(
                                "help",
                                "I can answer questions about Java, OOP, "
                                                + "Python, AI, Machine Learning, NLP, DBMS, "
                                                + "DSA, Operating Systems and Web Development.");

                // -----------------------------------
                // ABOUT
                // -----------------------------------

                responses.put(
                                "about",
                                "I'm an AI chatbot developed using Java. "
                                                + "I use NLP preprocessing, keyword-based "
                                                + "intent detection and a rule-based knowledge base.");

                // -----------------------------------
                // JAVA
                // -----------------------------------

                responses.put(
                                "java",
                                "Java is a high-level, object-oriented "
                                                + "programming language used to develop "
                                                + "web, desktop, mobile and enterprise applications.");

                // -----------------------------------
                // OOP
                // -----------------------------------

                responses.put(
                                "oop",
                                "OOP stands for Object-Oriented Programming. "
                                                + "Its four main principles are Encapsulation, "
                                                + "Inheritance, Polymorphism and Abstraction.");

                // -----------------------------------
                // PYTHON
                // -----------------------------------

                responses.put(
                                "python",
                                "Python is a high-level, interpreted programming "
                                                + "language known for its simple syntax and wide "
                                                + "use in AI, data science and automation.");

                // -----------------------------------
                // ARTIFICIAL INTELLIGENCE
                // -----------------------------------

                responses.put(
                                "ai",
                                "Artificial Intelligence (AI) is a technology "
                                                + "that enables machines to perform tasks that "
                                                + "normally require human intelligence.");

                // -----------------------------------
                // MACHINE LEARNING
                // -----------------------------------

                responses.put(
                                "machine_learning",
                                "Machine Learning is a branch of AI where "
                                                + "computers learn patterns from data and use "
                                                + "those patterns to make predictions or decisions.");

                // -----------------------------------
                // NLP
                // -----------------------------------

                responses.put(
                                "nlp",
                                "Natural Language Processing (NLP) is a branch "
                                                + "of AI that helps computers understand, "
                                                + "process and generate human language.");

                // -----------------------------------
                // DBMS
                // -----------------------------------

                responses.put(
                                "dbms",
                                "DBMS stands for Database Management System. "
                                                + "It is software used to store, manage and "
                                                + "retrieve data efficiently.");

                // -----------------------------------
                // DSA
                // -----------------------------------

                responses.put(
                                "dsa",
                                "DSA stands for Data Structures and Algorithms. "
                                                + "It helps programmers organize data and solve "
                                                + "computational problems efficiently.");

                // -----------------------------------
                // OPERATING SYSTEM
                // -----------------------------------

                responses.put(
                                "os",
                                "An Operating System is system software that "
                                                + "manages computer hardware and provides services "
                                                + "for application programs.");

                // -----------------------------------
                // WEB DEVELOPMENT
                // -----------------------------------

                responses.put(
                                "web_development",
                                "Web development involves creating websites "
                                                + "and web applications. Common technologies "
                                                + "include HTML, CSS and JavaScript.");

                // -----------------------------------
                // THANKS
                // -----------------------------------

                responses.put(
                                "thanks",
                                "You're welcome! 😊 I'm happy to help.");

                // -----------------------------------
                // GOODBYE
                // -----------------------------------

                responses.put(
                                "goodbye",
                                "Goodbye! 👋 Have a great day!");

                // -----------------------------------
                // UNKNOWN
                // -----------------------------------

                responses.put(
                                "unknown",
                                "I'm sorry, I don't understand that yet. "
                                                + "Try asking me about Java, OOP, Python, AI, "
                                                + "Machine Learning, NLP, DBMS, DSA, OS or Web Development.");
        }

        // ---------------------------------------
        // GET RESPONSE
        // ---------------------------------------

        public static String getResponse(String intent) {

                return responses.getOrDefault(
                                intent,
                                responses.get("unknown"));
        }
}