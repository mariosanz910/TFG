import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class Main {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Servir HTML
        server.createContext("/", exchange -> {
            String path = "web/index.html"; // Ruta al HTML en tu proyecto
            sendFile(exchange, path, "text/html");
        });

        // Servir JS
        server.createContext("/script.js", exchange -> {
            String path = "web/script.js"; // Ruta al JS
            sendFile(exchange, path, "application/javascript");
        });

        // Ruta API para recibir el nombre
        server.createContext("/api/nombre", exchange -> {
            if ("POST".equals(exchange.getRequestMethod())) {
                String nombre = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                System.out.println("Nombre recibido desde HTML/JS: " + nombre);
                String response = "OK";
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        });

        server.start();
        System.out.println("Servidor escuchando en http://localhost:8080");
    }

    private static void sendFile(HttpExchange exchange, String filePath, String contentType) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(filePath));
        exchange.getResponseHeaders().add("Content-Type", contentType);
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}
