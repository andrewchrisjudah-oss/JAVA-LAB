import java.net.*;
import java.io.*;
import java.util.Scanner;

public class LaptopSpecificationChecker {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter laptop specification website URL: ");
            String website = sc.nextLine();

            URL url = new URL(website);

            // InetAddress part
            InetAddress ip = InetAddress.getByName(url.getHost());

            System.out.println("\nHost Name: " + ip.getHostName());
            System.out.println("IP Address: " + ip.getHostAddress());

            // URLConnection part
            URLConnection connection = url.openConnection();

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            System.out.println("\nFetching laptop specification page...\n");

            String line;
            int count = 0;

            while ((line = br.readLine()) != null && count < 20) {
                System.out.println(line);
                count++;
            }

            br.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}