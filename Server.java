import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class Server {
    public static void main(String[] args) throws Exception {
        final ServerSocket server = new ServerSocket(8080);
        System.out.println("Listing for connection to port 8080");
        boolean running = true;

        while (running) {
            final Socket client = server.accept();
            System.out.println(client);
            // 1. Read HTTP request from the client socket
            InputStreamReader isr = new InputStreamReader(client.getInputStream());
            BufferedReader reader = new BufferedReader(isr);
            String line = reader.readLine();

            if (line != null && line.contains("GET /shutdown"))
                running = false;
            
            System.out.println("Request Line" + line);
            while (line != null && !line.isEmpty()) {
                line = reader.readLine();
            }
            // 2. Prepare an HTTP response (Simple send date to the client demo)
            Date today = new Date();
            System.out.println(today);
            String httpResponse = "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/plain\r\n" +
                    "Content-Length: " + today.toString().length() + "\r\n" + "\r\n" + today.toString();
            client.getOutputStream().write(httpResponse.getBytes("UTF-8"));

            // 3. Send HTTP response to the client
            // 4. Close the socket
            client.close();
            System.out.println("Client coonection close");
        }
        server.close();
        System.out.println("Server Close");
    }
}
