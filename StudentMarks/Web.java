import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.function.Function;

public class Web {
    public static void start(Function<Map<String,String>,String> handler) throws IOException {
        HttpServer s = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);
        s.createContext("/", ex -> {
            byte[] out;
            if (ex.getRequestMethod().equals("POST")) {
                Map<String,String> p = new HashMap<>();
                String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                for (String pair : body.split("&")) {
                    String[] kv = pair.split("=", 2);
                    if (kv.length == 2) p.put(kv[0], URLDecoder.decode(kv[1], StandardCharsets.UTF_8).trim());
                }
                String reply;
                try { reply = handler.apply(p); }
                catch (NumberFormatException e) { reply = "Error: please enter a valid number."; }
                catch (Exception e) { reply = "Error: " + e.getMessage(); }
                out = reply.getBytes(StandardCharsets.UTF_8);
                ex.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
            } else {
                out = Files.readAllBytes(Path.of("index.html"));
                ex.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            }
            ex.sendResponseHeaders(200, out.length);
            ex.getResponseBody().write(out);
            ex.close();
        });
        s.start();
        System.out.println("Open http://localhost:8080  (Ctrl+C to stop)");
    }
}