package gui;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;

import logic.Encryption;
import logic.RSAkey;
import network.NetworkManager;


public class NewMainWindow extends JFrame {
    NetworkManager network;
    Encryption encrypt = new Encryption();
    // Needs to be here so the detailChange function can access it
    JTextArea outPlainText = new JTextArea();
    JTextArea outCiphertext = new JTextArea();
    JTextArea inPlainText = new JTextArea();
    JTextArea inCiphertext = new JTextArea();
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
            offline.setSelected(true);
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
            JLabel connectionStatus = new JLabel("Not Connected");
            toolBar.add(connectionStatus);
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
        // Details Area
            JPanel details = new JPanel();
            details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
            details.setAlignmentY(Component.TOP_ALIGNMENT);
            JLabel title = new JLabel("Details");
            title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));
        // Sent message information
            JLabel outPlainTextLabel = new JLabel("Plaintext Message Sent");
            outPlainTextLabel.setFont(outPlainTextLabel.getFont().deriveFont(Font.PLAIN, 14f));
            outPlainText.setEditable(false);
            outPlainText.setLineWrap(true);
            outPlainText.setWrapStyleWord(true);
            JScrollPane outPlainScroll = new JScrollPane(outPlainText);
            outPlainText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            JPanel outPlainDetails = new JPanel(new BorderLayout());
            outPlainDetails.add(outPlainTextLabel, BorderLayout.NORTH);
            outPlainDetails.add(outPlainScroll, BorderLayout.CENTER);
            JLabel outCipherTextLabel = new JLabel("Ciphertext Sent");
            outCipherTextLabel.setFont(outCipherTextLabel.getFont().deriveFont(Font.PLAIN, 14f));
            outCiphertext.setEditable(false);
            outCiphertext.setLineWrap(true);
            outCiphertext.setWrapStyleWord(true);
            JScrollPane outCiphertextScroll = new JScrollPane(outCiphertext);
            outCiphertext.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            JPanel outCipherDetails = new JPanel(new BorderLayout());
            outCipherDetails.add(outCipherTextLabel, BorderLayout.NORTH);
            outCipherDetails.add(outCiphertextScroll, BorderLayout.CENTER);
        // Incoming message information
            JLabel inPlainTextLabel = new JLabel("Plaintext Message Received");
            inPlainTextLabel.setFont(inPlainTextLabel.getFont().deriveFont(Font.PLAIN, 14f));
            inPlainText.setEditable(false);
            inPlainText.setLineWrap(true);
            inPlainText.setWrapStyleWord(true);
            JScrollPane inPlainScroll = new JScrollPane(inPlainText);
            inPlainText.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            JPanel inPlainDetails = new JPanel(new BorderLayout());
            inPlainDetails.add(inPlainTextLabel, BorderLayout.NORTH);
            inPlainDetails.add(inPlainScroll, BorderLayout.CENTER);
            JLabel inCipherTextLabel = new JLabel("Ciphertext Recieved");
            inCipherTextLabel.setFont(inCipherTextLabel.getFont().deriveFont(Font.PLAIN, 14f));
            inCiphertext.setEditable(false);
            inCiphertext.setLineWrap(true);
            inCiphertext.setWrapStyleWord(true);
            JScrollPane inCiphertextScroll = new JScrollPane(inCiphertext);
            inCiphertext.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            JPanel inCipherDetails = new JPanel(new BorderLayout());
            inCipherDetails.add(inCipherTextLabel, BorderLayout.NORTH);
            inCipherDetails.add(inCiphertextScroll, BorderLayout.CENTER);
        // Assemble Details / Correct Alignment
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        outPlainDetails.setAlignmentX(Component.LEFT_ALIGNMENT);
        outCipherDetails.setAlignmentX(Component.LEFT_ALIGNMENT);
        inPlainDetails.setAlignmentX(Component.LEFT_ALIGNMENT);
        inCipherDetails.setAlignmentX(Component.LEFT_ALIGNMENT);
        details.add(title);   
        details.add(outPlainDetails);
        details.add(outCipherDetails);
        details.add(inPlainDetails);
        details.add(inCipherDetails);
        // Split Plane / Add to frame
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, chatSection, details);
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);
        // FUNCTIONALITY
        // Network
        network = new NetworkManager(
        // Incoming message
        message -> SwingUtilities.invokeLater(() -> {
            chatArea.append("[Them]: " + message + "\n");
            if (encryptChoice.getSelectedItem().equals("Unencrypted")) {
                detailChange("", "", message, message);
            } else if (encryptChoice.getSelectedItem().equals("RSA")) {
                detailChange("", "", message, network.rsaRecentCipher.toString());
            }
        }),
        // Connection status
        status -> SwingUtilities.invokeLater(() -> {
            chatArea.append("[Network]: " + status + "\n");
        }),
        // Public Key
        encrypt
        );
        // send Input
            send.addActionListener(e -> {
                String inputTextString = inputText.getText();
                if (!(inputTextString.isEmpty())) {
                    // Unencrypted
                    if (encryptChoice.getSelectedItem().equals("Unencrypted")) {
                        chatArea.append("[You] (Sending Unencrypted): " + inputTextString + "\n");
                        if (online.isSelected() == true) {
                            try {
                            chatArea.append("[Network]: Sending message..." + "\n");
                            network.sendData(ByteBuffer.allocate(4).putInt(0).array());
                            network.sendData(inputTextString.getBytes(StandardCharsets.UTF_8));
                            chatArea.append("[Network]: Message Sent!" + "\n");
                            detailChange(inputTextString, inputTextString, "", "");
                            inputText.setText("");
                            } catch (IOException ex) {
                                chatArea.append("[Network]: Failed to send message: " + ex.getMessage() + "\n");
                            }
                        } else {
                            chatArea.append("[Local]: Sending message..." + "\n");
                            chatArea.append("[Local]: Message Sent!" + "\n");
                            chatArea.append("[You]: (Sent Unencrypted): " + inputTextString + "\n");
                            detailChange(inputTextString, inputTextString, inputTextString, inputTextString);
                            inputText.setText("");
                        }
                    // RSA
                    } else if (encryptChoice.getSelectedItem().equals("RSA")) {
                        chatArea.append("[You] (Sending via RSA): " + inputTextString + "\n");
                        if (online.isSelected()) {
                            try {
                            chatArea.append("[Network]: Requesting recipient public key" + "\n");
                            network.sendData(ByteBuffer.allocate(4).putInt(2).array());
                            chatArea.append("[Network]: Public key received" + "\n");
                            chatArea.append("[Encryption]: Encrypting message" + "\n");
                            BigInteger encryptedMessage = encrypt.encryptStringWithPubKey(inputTextString, network.recievedPubKey);
                            chatArea.append("[Network]: Sending encrypted message" + "\n");
                            network.sendData(ByteBuffer.allocate(4).putInt(1).array());
                            network.sendData(encryptedMessage.toByteArray());
                            chatArea.append("[Network]: Encrypted message sent!" + "\n");
                            detailChange(inputTextString, encryptedMessage.toString(), "", "");
                            inputText.setText("");
                            } catch (IOException ex2) {
                                chatArea.append("[Network]: Failed to send message: " + ex2.getMessage() + "\n");
                            }
                        } else {
                            chatArea.append("[Local]: Requesting recipient public key" + "\n");
                            chatArea.append("[Local]: Public key received" + "\n");
                            chatArea.append("[Encryption]: Encrypting message" + "\n");
                            BigInteger encryptedLocalMessage = encrypt.encryptString(inputTextString);
                            chatArea.append("[Local]: Sending encrypted message" + "\n");
                            chatArea.append("[Local]: Encrypted message sent!" + "\n");
                            chatArea.append("[You] (Sent via RSA): " + encrypt.decryptString(encryptedLocalMessage) + "\n");
                            detailChange(encrypt.decryptString(encryptedLocalMessage), encryptedLocalMessage.toString(), encrypt.decryptString(encryptedLocalMessage), encryptedLocalMessage.toString());
                            inputText.setText("");
                        }
                    }
                }
            });
        // host Input
        host.addActionListener(e -> {
            if (online.isSelected()) {
                network.startServer(5000);
            } else {
                chatArea.append("[Network]: Failed, make sure online mode is turned on" + "\n");
            }     
        });
        // connect Input
        connect.addActionListener(e -> {
            if (online.isSelected()) {
                network.close();
                String ip = JOptionPane.showInputDialog(this, "Enter the server IP address");
                if (ip != null && !ip.isBlank()) {
                    network.connectToServer(ip.trim(), 5000);
                }
            } else {
                chatArea.append("[Network]: Failed, make sure online mode is turned on" + "\n");
            }
        });
        offline.addActionListener(e -> {
           network.close();
        });
        online.addActionListener(e -> {
            
        });
    }
    // Change details if needed
    public void detailChange(String outPlain, String outCipher, String inPlain, String inCipher) {
        if (!outPlain.equals("")) {
            outPlainText.setText(outPlain);
        }
        if (!outCipher.equals("")) {
            outCiphertext.setText(outCipher);
        }
        if (!inPlain.equals("")) {
            inPlainText.setText(inPlain);
        }
        if (!inCipher.equals("")) {
            inCiphertext.setText(inCipher);
        }
    }
    
}
