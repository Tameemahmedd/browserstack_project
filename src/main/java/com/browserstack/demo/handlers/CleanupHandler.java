package com.browserstack.demo.handlers;


import com.browserstack.demo.service.WebBrowserService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class CleanupHandler implements HttpHandler {

    private final WebBrowserService webBrowserService;

    public CleanupHandler(WebBrowserService webBrowserService) {
        this.webBrowserService = webBrowserService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Map<String, String> params = queryToMap(exchange.getRequestURI().getQuery());
        String browser = params.get("browser");

        webBrowserService.cleanupBrowser(browser);

        String response = "Browser session cleaned up successfully.";
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }

    private Map<String, String> queryToMap(String query) {
        Map<String, String> result = new HashMap<>();
        if (query == null) return result;
        for (String param : query.split("&")) {
            String[] entry = param.split("=");
            if (entry.length > 1) {
                result.put(entry[0], entry[1]);
            } else {
                result.put(entry[0], "");
            }
        }
        return result;
    }
}