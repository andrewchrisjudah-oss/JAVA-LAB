import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class Server extends JFrame {

    static List<ClientInfo> clients = new ArrayList<>();
    static final String MULTICAST_ADDRESS = "230.0.0.0";
    static final int MULTICAST_PORT = 4446;
    
    private JTextArea messageArea;
    private JList<String> clientListView;
    private DefaultListModel<String> clientListModel;
    private static Server instance;

    public Server() {
        setTitle("Laptop Spec Server");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        instance = this;
        
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        
        clientListModel = new DefaultListModel<>();
        clientListView = new JList<>(clientListModel);
        clientListView.setPreferredSize(new java.awt.Dimension(0, 150));
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Server Status:"));
        panel.add(new JScrollPane(messageArea));
        panel.add(new JLabel("Connected Clients:"));
        panel.add(new JScrollPane(clientListView));
        
        add(panel);
        setVisible(true);
        
        updateUI("Server started - waiting for connections...");
        
        new Thread(this::runServer).start();
    }

    private void runServer() {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            updateUI("Laptop Spec Server Started...");

            new Thread(() -> sendUpdates()).start();

            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start();
            }

        } catch (Exception e) {
            updateUI("Server Error: " + e.getMessage());
        }
    }

    static class ClientHandler extends Thread {
        Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                String clientName = in.readLine();

                clients.add(new ClientInfo(
                        socket.getInetAddress().toString(),
                        socket.getPort(),
                        clientName));

                String clientInfo = clientName + " (" + socket.getInetAddress().toString() + ":" + socket.getPort() + ")";
                updateUI(clientName + " Registered!");
                updateClientList();

            } catch (Exception e) {
                updateUI("Client Handler Error: " + e.getMessage());
            }
        }
    }

    static void sendUpdates() {
        try {
            Thread.sleep(3000);
            
            MulticastSocket multicastSocket = new MulticastSocket();
            InetAddress group = InetAddress.getByName(MULTICAST_ADDRESS);

            String fullMessage = "Laptop Update: System is running smoothly!";
            DatagramPacket packet = new DatagramPacket(
                    fullMessage.getBytes(),
                    fullMessage.length(),
                    group,
                    MULTICAST_PORT);

            updateUI("Sending: " + fullMessage);
            multicastSocket.send(packet);
            multicastSocket.close();

        } catch (Exception e) {
            updateUI("Multicast Error: " + e.getMessage());
        }
    }

    private static void updateUI(String message) {
        if (instance != null) {
            SwingUtilities.invokeLater(() -> instance.messageArea.append(message + "\n"));
        }
    }

    private static void updateClientList() {
        if (instance != null) {
            SwingUtilities.invokeLater(() -> {
                instance.clientListModel.clear();
                for (ClientInfo client : clients) {
                    instance.clientListModel.addElement(client.name + " - " + client.ip + ":" + client.port);
                }
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Server());
    }
}

class ClientInfo {
    String ip;
    int port;
    String name;

    ClientInfo(String ip, int port, String name) {
        this.ip = ip;
        this.port = port;
        this.name = name;
    }
}
    

