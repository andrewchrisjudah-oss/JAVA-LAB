import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import java.security.SecureRandom;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LaptopSpecChecker extends Application {

    private Label hostNameLabel;
    private Label ipAddressLabel;
    private Label statusLabel;
    private TextArea dataArea;

    @Override
    public void start(Stage primaryStage) {
        // Create UI Components
        Label titleLabel = new Label("LAPTOP SPECIFICATION CHECKER");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        hostNameLabel = new Label("Host Name: ");
        ipAddressLabel = new Label("IP Address: ");
        statusLabel = new Label("Status: ");

        dataArea = new TextArea();
        dataArea.setWrapText(true);
        dataArea.setEditable(false);
        dataArea.setPrefRowCount(15);

        Button fetchButton = new Button("Fetch Server Info");
        fetchButton.setStyle("-fx-font-size: 12; -fx-padding: 10;");
        fetchButton.setOnAction(e -> fetchServerInfo());

        // Layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
            titleLabel,
            new Label("-----------------------------"),
            hostNameLabel,
            ipAddressLabel,
            statusLabel,
            new Label(""),
            new Label("Server Data:"),
            dataArea,
            fetchButton
        );

        Scene scene = new Scene(root, 700, 600);
        primaryStage.setTitle("Laptop Specification Checker");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Auto-fetch on startup
        fetchServerInfo();
    }

    private void fetchServerInfo() {
        new Thread(() -> {
            try {
                // Disable SSL certificate verification
                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, new javax.net.ssl.TrustManager[]{new javax.net.ssl.X509TrustManager() {
                    public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTr usted(java.security.cert.X509Certificate[] certs, String authType) {}
                    public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {}
                }}, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
              
                InetAddress address = InetAddress.getByName("https://christuniversity.in");

                Platform.runLater(() -> {
                    hostNameLabel.setText("Host Name: " + address.getHostName());
                    ipAddressLabel.setText("IP Address: " + address.getHostAddress());
                });

                if (address.isReachable(3000)) {
                    Platform.runLater(() -> statusLabel.setText("Status: Server is reachable"));
                } else {
                    Platform.runLater(() -> statusLabel.setText("Status: Server is NOT reachable"));
                    return;
                }

             
                URI uri = new URI("https://www.lenovo.com");
                URL url = uri.toURL();

                URLConnection connection = url.openConnection();
                if (connection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) connection).setRequestMethod("GET");
                }
                connection.setConnectTimeout(5000);

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );

                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
                reader.close();

                // Clean HTML content
                String htmlContent = content.toString();
                String cleanContent = htmlContent
                    .replaceAll("<[^>]*>", "\n")
                    .replaceAll("\\n\\s*\\n", "\n")
                    .trim();

                Platform.runLater(() -> dataArea.setText(cleanContent));

            } catch (Exception e) {
                Platform.runLater(() -> dataArea.setText("An error occurred:\n" + e.getMessage()));
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        launch(args);
    }}