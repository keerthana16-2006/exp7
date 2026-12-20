
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class App {
    public static void main(String[] args) throws Exception {

        String version = System.getenv("APP_VERSION");

        if (version == null) {
            version = "v1.0";
        }

        HttpServer server = HttpServer.create(
            new InetSocketAddress(5000), 0
        );

        String appVersion = version;

        server.createContext("/", exchange -> {

            String response =
                "<h1>Hello Students! Running Container Build: "
                + appVersion + "</h1>";

            byte[] data = response.getBytes("UTF-8");

            exchange.sendResponseHeaders(200, data.length);

            OutputStream os = exchange.getResponseBody();
            os.write(data);
            os.close();
        });

        server.start();

        System.out.println("Server running on port 5000");
    }
}
