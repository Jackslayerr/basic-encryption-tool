package gui;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import com.formdev.flatlaf.FlatLightLaf;

public class NewMainWindow extends JFrame {
    public NewMainWindow() {
        // Basic Window Setup
        setTitle("Basic Encryption Tool");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        // Tool Bar
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
            // Toggle Offline/Online
            ButtonGroup onlineToggle = new ButtonGroup();
            JToggleButton offline = new JToggleButton("Offline");
            JToggleButton online = new JToggleButton("Online");
            onlineToggle.add(offline);
            onlineToggle.add(online);
            toolBar.add(offline);
            toolBar.add(online);
            // Encryption Dropdown
            String[] options = {"Unencrypted", "RSA"};
            JComboBox<String> encryptChoice = new JComboBox<>(options);
            encryptChoice.setMaximumSize(encryptChoice.getPreferredSize());
            toolBar.add(encryptChoice);
            // Host/Connect Buttons
            JButton host = new JButton("Host");
            JButton connect = new JButton("Connect");
            toolBar.add(host);
            toolBar.add(connect);
            // Add Glue (To push status to the right)
            toolBar.add(Box.createHorizontalGlue());
            // Status
            JLabel status = new JLabel("Not Connected");
            toolBar.add(status);
        add(toolBar, BorderLayout.NORTH);
        // Chat Section
            JPanel chatSection = new JPanel();
            chatSection.setLayout(new BoxLayout(chatSection, BoxLayout.Y_AXIS));
            JTextArea chatArea = new JTextArea();
            chatArea.setEditable(false);
            JScrollPane chatScroll = new JScrollPane(chatArea);
            chatScroll.setMaximumSize(getMaximumSize());
            JPanel sendSection  = new JPanel();
            sendSection.setLayout(new BoxLayout(sendSection, BoxLayout.X_AXIS));
            JTextField inputText = new JTextField();
            inputText.setMaximumSize(getPreferredSize());
            JButton send = new JButton("Send");
            sendSection.add(inputText);
            sendSection.add(send);
            chatSection.add(chatScroll);
            chatSection.add(sendSection);
        //add(chatSection, BorderLayout.CENTER);
        // Details Area
            JPanel details = new JPanel();
            details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
            JLabel title = new JLabel("Details");
            title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        // Sent message information
            JLabel outPlainTextLabel = new JLabel("Plaintext Message");
            JTextArea outPlainText = new JTextArea();
            outPlainText.setEditable(false);
            JLabel outCipherTextLabel = new JLabel("Ciphertext Sent");
            JTextArea outCiphertext = new JTextArea();
            outCiphertext.setEditable(false);
        // Incoming message information
            JLabel inPlainTextLabel = new JLabel("Plaintext Message Recieved");
            JTextArea inPlainText = new JTextArea();
            inPlainText.setEditable(false);
            JLabel inCipherTextLabel = new JLabel("Ciphertext Recieved");
            JTextArea inCiphertext = new JTextArea();
            inCiphertext.setEditable(false);
        // Assemble Details
        details.add(title);
        details.add(outPlainTextLabel);
        details.add(outPlainText);
        details.add(outCipherTextLabel);
        details.add(outCiphertext);
        details.add(inPlainTextLabel);
        details.add(inPlainText);
        details.add(inCipherTextLabel);
        details.add(inCiphertext);
        // Split Plane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, chatSection, details);
        add(splitPane, BorderLayout.CENTER);
    }
}
