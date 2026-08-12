import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;
    private JLabel statusLabel;

    // ---------------------------------------
    // COLORS
    // ---------------------------------------

    private final Color HEADER_COLOR = new Color(35, 40, 60);
    private final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private final Color INPUT_COLOR = Color.WHITE;
    private final Color USER_COLOR = new Color(40, 90, 180);

    // ---------------------------------------
    // CONSTRUCTOR
    // ---------------------------------------

    public ChatbotGUI() {

        setTitle("AI Java Chatbot");

        setSize(750, 650);

        setMinimumSize(new Dimension(600, 500));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // =======================================
        // HEADER
        // =======================================

        JPanel headerPanel = new JPanel(new BorderLayout());

        headerPanel.setBackground(HEADER_COLOR);

        headerPanel.setBorder(
                new EmptyBorder(15, 20, 15, 20));

        JPanel titlePanel = new JPanel(
                new BorderLayout());

        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel(
                "🤖  AI JAVA CHATBOT");

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24));

        JLabel subtitleLabel = new JLabel(
                "NLP-Based Rule Chatbot");

        subtitleLabel.setForeground(
                new Color(200, 205, 215));

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(
                titleLabel,
                BorderLayout.NORTH);

        titlePanel.add(
                subtitleLabel,
                BorderLayout.SOUTH);

        // Status

        statusLabel = new JLabel(
                "● Online");

        statusLabel.setForeground(
                new Color(100, 220, 130));

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 13));

        headerPanel.add(
                titlePanel,
                BorderLayout.WEST);

        headerPanel.add(
                statusLabel,
                BorderLayout.EAST);

        add(
                headerPanel,
                BorderLayout.NORTH);

        // =======================================
        // CHAT AREA
        // =======================================

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        chatArea.setFont(
                new Font("Arial", Font.PLAIN, 15));

        chatArea.setBackground(
                BACKGROUND_COLOR);

        chatArea.setForeground(
                Color.DARK_GRAY);

        chatArea.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(
                chatArea);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder());

        add(
                scrollPane,
                BorderLayout.CENTER);

        // =======================================
        // BOTTOM PANEL
        // =======================================

        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10));

        bottomPanel.setBackground(
                BACKGROUND_COLOR);

        bottomPanel.setBorder(
                new EmptyBorder(10, 15, 15, 15));

        // Input field

        inputField = new JTextField();

        inputField.setFont(
                new Font("Arial", Font.PLAIN, 16));

        inputField.setBackground(
                INPUT_COLOR);

        inputField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 215, 225)),
                        new EmptyBorder(10, 10, 10, 10)));

        // Send button

        sendButton = new JButton(
                "Send");

        sendButton.setFont(
                new Font("Arial", Font.BOLD, 14));

        sendButton.setForeground(
                Color.WHITE);

        sendButton.setBackground(
                USER_COLOR);

        sendButton.setFocusPainted(false);

        sendButton.setBorder(
                new EmptyBorder(10, 20, 10, 20));

        // Clear button

        clearButton = new JButton(
                "Clear");

        clearButton.setFont(
                new Font("Arial", Font.BOLD, 13));

        clearButton.setFocusPainted(false);

        // Add components

        bottomPanel.add(
                inputField,
                BorderLayout.CENTER);

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST);

        bottomPanel.add(
                clearButton,
                BorderLayout.WEST);

        add(
                bottomPanel,
                BorderLayout.SOUTH);

        // =======================================
        // EVENTS
        // =======================================

        sendButton.addActionListener(
                this::sendMessage);

        inputField.addActionListener(
                this::sendMessage);

        clearButton.addActionListener(
                e -> clearChat());

        // =======================================
        // WELCOME MESSAGE
        // =======================================

        addBotMessage(
                "Hello! 👋 Welcome to AI Java Chatbot.");

        addBotMessage(
                "I can answer questions about Java, Python, "
                        + "AI, NLP, DBMS, DSA and Operating Systems.");
    }

    // =======================================
    // SEND MESSAGE
    // =======================================

    private void sendMessage(ActionEvent event) {

        String input = inputField.getText().trim();

        // Empty input validation

        if (input.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a message.",
                    "Empty Message",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        // Display user message

        addUserMessage(input);

        // Generate response

        String response = Chatbot.getResponse(input);

        // Display bot response

        addBotMessage(response);

        // Clear input

        inputField.setText("");

        inputField.requestFocus();

        // Check goodbye

        String intent = NLPProcessor.detectIntent(input);

        if (intent.equals("goodbye")) {

            statusLabel.setText(
                    "● Offline");

            statusLabel.setForeground(
                    Color.LIGHT_GRAY);

            JOptionPane.showMessageDialog(
                    this,
                    "Thank you for chatting! 👋");

            System.exit(0);
        }
    }

    // =======================================
    // USER MESSAGE
    // =======================================

    private void addUserMessage(String message) {

        String time = getCurrentTime();

        chatArea.append(
                "You  [" + time + "]\n");

        chatArea.append(
                message + "\n\n");

        scrollToBottom();
    }

    // =======================================
    // BOT MESSAGE
    // =======================================

    private void addBotMessage(String message) {

        String time = getCurrentTime();

        chatArea.append(
                "🤖 Bot  [" + time + "]\n");

        chatArea.append(
                message + "\n\n");

        scrollToBottom();
    }

    // =======================================
    // CURRENT TIME
    // =======================================

    private String getCurrentTime() {

        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm");

        return formatter.format(
                new Date());
    }

    // =======================================
    // CLEAR CHAT
    // =======================================

    private void clearChat() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear the chat?",
                "Clear Chat",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            chatArea.setText("");

            addBotMessage(
                    "Chat cleared. How can I help you?");
        }
    }

    // =======================================
    // AUTO SCROLL
    // =======================================

    private void scrollToBottom() {

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());
    }

    // =======================================
    // MAIN METHOD
    // =======================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatbotGUI chatbotGUI = new ChatbotGUI();

            chatbotGUI.setVisible(true);
        });
    }
}



