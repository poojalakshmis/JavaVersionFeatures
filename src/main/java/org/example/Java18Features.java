package org.example;

public class Java18Features {
    public static void main(String[] args) throws Exception {
        com.sun.net.httpserver.HttpServer server =
                com.sun.net.httpserver.HttpServer.create(
                        new java.net.InetSocketAddress(8080), 0);
        server.createContext("/", ex -> {
            String response = "Hello from Java 18!";
            ex.sendResponseHeaders(200, response.getBytes().length);
            ex.getResponseBody().write(response.getBytes());
            ex.close();
        });
        server.start();
    }
}