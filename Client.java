import javax.swing.*;
import java.io.*;
import java.net.*;

public class Client extends JFrame {

    static final String MULTICAST_ADDRESS = "230.0.0.0";
    static final int MULTICAST_PORT = 4446;
    
    private JTextArea messageArea;
    private JLabel statusLabel;

    public Client() {
        setTitle("Laptop Client");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        
        statusLabel = new JLabel("Status: Connecting...");
        statusLabel.setFont(statusLabel.getFont().deriveFont(12f));
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Client Messages:"));
        panel.add(new JScrollPane(messageArea));
        panel.add(statusLabel);
        
        add(panel);
        setVisible(true);
        
        // Start network communication in background thread
        new Thread(this::connectAndListen).start();
    }

    private void connectAndListen() {
        try {
            Socket socket = new Socket("localhost", 5000);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String name = "Client_User";
            updateUI("Registering as: " + name, "connecting");
            out.println(name);

            MulticastSocket multicastSocket = new MulticastSocket(MULTICAST_PORT);
            InetAddress group = InetAddress.getByName(MULTICAST_ADDRESS);
            multicastSocket.joinGroup(group);

            updateUI("Joined Laptop Update Group...", "connected");

            while (true) {
                byte[] buffer = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                multicastSocket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                updateUI("Received: " + message, "received");
            }

        } catch (Exception e) {
            updateUI("Client Error: " + e.getMessage(), "error");
        }
    }

    private void updateUI(String message, String status) {
        SwingUtilities.invokeLater(() -> {
            messageArea.append(message + "\n");
            if ("connected".equals(status)) {
                statusLabel.setText("Status: Connected");
                statusLabel.setForeground(new java.awt.Color(0, 128, 0));
            } else if ("error".equals(status)) {
                statusLabel.setText("Status: Error");
                statusLabel.setForeground(java.awt.Color.RED);
            } else if ("received".equals(status)) {
                statusLabel.setText("Status: Received Message");
                statusLabel.setForeground(new java.awt.Color(0, 128, 0));
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Client());
    }
}
 