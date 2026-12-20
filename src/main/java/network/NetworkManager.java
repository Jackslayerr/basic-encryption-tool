package network;

import java.net.*;
import java.io.*;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import logic.ByteTranslations;
import logic.RSAkey;
import logic.Encryption;

public class NetworkManager {
    // Sockets
    private Socket socket;
    private ServerSocket serverSocket;

    // Handles Inputs and Outputs
    private DataInputStream dataInput;
    private DataOutputStream dataOutput;

    // Public Key
    public RSAkey pubKey;

    // Encryption
    private Encryption encrypt;

    // Calls when a message arrives
    private BiConsumer<String, BigInteger> onMessage;
    // Calls when network status changes
    private Consumer<String> onStatus;
    // Represents what data is coming through
    private int dataType = -1;
    // Recent Reception
    private byte[] recentData;
    // Recent Reception Types
    public String recievedString;
    public BigInteger recievedBigInt;
    public RSAkey recievedPubKey;



    // Refrence the incoming encryption type
    public String incomingEncryptionType = "Unencrypted";

    // Status Label
    private JLabel statusLabel;

    public NetworkManager(BiConsumer<String, BigInteger> onMessage, Consumer<String> onStatus, Encryption encrypt, JLabel statusLabel) {
        this.onMessage = onMessage;
        this.onStatus = onStatus;
        this.pubKey = encrypt.getPublicKey();
        this.encrypt = encrypt;
        this.statusLabel = statusLabel;
    }

    // Host a connection
    public void startServer(int port) {
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(port);
                onStatus.accept("Waiting for connection...");
                socket = serverSocket.accept();
                serverSocket.close();
                setupConnection();
                onStatus.accept("Client Connected!");
                SwingUtilities.invokeLater(() -> statusLabel.setText("Connected to: " + socket.getInetAddress().getHostAddress()));
                onStatus.accept("Public keys exchanged");
                listen();
            } catch (IOException e) {
                onStatus.accept("Error: " + e);
            }
        }).start();
    }
    // Connect to another computer
    public void connectToServer(String ip, int port) {
        new Thread(() -> {
            try {
                socket = new Socket();
                socket.connect(new InetSocketAddress(ip, port), 5000);
                setupConnection();
                onStatus.accept("Client Connected!");
                SwingUtilities.invokeLater(() -> statusLabel.setText("Connected to: " + socket.getInetAddress().getHostAddress()));
                onStatus.accept("Public keys exchanged");
                listen();
            } catch (IOException e) {
                onStatus.accept("Error: " + e);
            }
        }).start();
    }
    // Setup input and output streams
    private void setupConnection() throws IOException {
        dataType = -1;
        dataInput = new DataInputStream(socket.getInputStream());
        dataOutput = new DataOutputStream(socket.getOutputStream());
        sendData(ByteBuffer.allocate(4).putInt(3).array());
        sendData(pubKey.toBytes());
    }
    // Continously listen for messages
    // How the data sending works is that the first 4 bytes of the data is an integer that represents what type of data is being sent. The rest of the data is the actual data.
        // -1 Nothing (Waiting)
        // 0 = String
        // 1 = BigInteger
        // 2 = Request Public Key
        // 3 = Public Key
    private void listen() throws IOException {
        Socket currentSocket = socket;
        try {
            while (!socket.isClosed()) {
            recentData = receiveData();
            if (dataType == -1) {
                dataType = ByteTranslations.byteToInt(recentData);
                // Incoming Public Key Request
                if (dataType == 2) {
                    dataType = -1;
                }
                continue;
            } else {
                // Incoming String
                if (dataType == 0) {
                    recievedString = ByteTranslations.byteToString(recentData);
                    incomingEncryptionType = "Unencrypted";
                    onMessage.accept(recievedString, null);
                    dataType = -1;
                // Incoming BigInteger
                } else if (dataType == 1) {
                    recievedBigInt = ByteTranslations.byteToBigInt(recentData);
                    recievedString = encrypt.decryptString(recievedBigInt);
                    incomingEncryptionType = "RSA-2048";
                    onMessage.accept(recievedString, recievedBigInt);
                    dataType = -1;
                // Incoming Public Key
                } else if (dataType == 3) {
                    recievedPubKey = ByteTranslations.byteToKey(recentData);
                    dataType = -1;
                }
            }
            
            }
        } finally {
            currentSocket.close();
            if (currentSocket == socket) {
                onStatus.accept("Connection closed");
                SwingUtilities.invokeLater(() -> statusLabel.setText("Not Connected"));
            }
        }
        
        
    }
    // Send Data
    public synchronized void sendData(byte[] data) throws IOException {
        if (socket == null || socket.isClosed() || dataOutput == null) {
            throw new IOException("Not connected");
        }
        dataOutput.writeInt(data.length);
        dataOutput.write(data);
        dataOutput.flush();
    }
    // Recieve Data
    public byte[] receiveData() throws IOException {
        int length = dataInput.readInt();
        if (length < 0 || length > 10_000_000) {
            throw new IOException("Invalid data length");
        }
        byte[] data = new byte[length];
        dataInput.readFully(data);
        return data;
    }
    // Close connection
    public void close() {
        try {
            if (socket != null) {
                socket.close();
                statusLabel.setText("Not Connected");
            }
            if (serverSocket != null) {
                serverSocket.close();
                statusLabel.setText("Not Connected");
            }
        } catch (IOException e) {

        }
    }
}
