import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AIChatBot extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    // Rule-based FAQ database
    private HashMap<String, String> knowledgeBase;

    public AIChatBot() {
        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat display area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(chatArea);
        add(scroll, BorderLayout.CENTER);

        // Input area
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(this);
        inputField.addActionListener(this);

        initKnowledgeBase();

        setVisible(true);
    }

    private void initKnowledgeBase() {
        knowledgeBase = new HashMap<>();
        // Add FAQs here
        knowledgeBase.put("hi", "Hello! How can I help you?");
        knowledgeBase.put("hello", "Hi there!");
        knowledgeBase.put("your name", "I am a Java-based chatbot.");
        knowledgeBase.put("help", "I can answer basic questions. Try asking about 'Java', 'AI', or 'college'.");
        knowledgeBase.put("java", "Java is a popular programming language used for web, mobile, and desktop apps.");
        knowledgeBase.put("ai", "AI stands for Artificial Intelligence. It allows machines to mimic human behavior.");
        knowledgeBase.put("bye", "Goodbye! Have a great day.");
        knowledgeBase.put("college", "College is a place for higher education where you gain skills and a degree.");
        knowledgeBase.put("thanks", "You're welcome!");
    }

    private String getResponse(String userInput) {
        userInput = userInput.toLowerCase().trim();

        for (String key : knowledgeBase.keySet()) {
            if (userInput.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "Sorry, I didn't understand that. Can you try rephrasing?";
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String userText = inputField.getText();
        if (userText.isEmpty()) return;

        chatArea.append("You: " + userText + "\n");
        String response = getResponse(userText);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AIChatBot());
    }
}
