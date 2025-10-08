import com.browserstack.demo.config.WebDriverManager;
import com.browserstack.demo.handlers.CleanupHandler;
import com.browserstack.demo.handlers.GetUrlHandler;
import com.browserstack.demo.handlers.StartHandler;
import com.browserstack.demo.handlers.StopHandler;
import com.browserstack.demo.service.WebBrowserService;
import com.browserstack.demo.service.WebBrowserServiceImpl;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args){
        WebDriverManager webDriverManager=new WebDriverManager();
        WebBrowserService webBrowserService= new WebBrowserServiceImpl(webDriverManager);
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            server.createContext("/start",new StartHandler(webBrowserService));
            server.createContext("/stop", new StopHandler(webBrowserService));
            server.createContext("/geturl", new GetUrlHandler(webBrowserService));
            server.createContext("/cleanup", new CleanupHandler(webBrowserService));

            server.setExecutor(null);
            server.start();

            System.out.println("Server started on port 8080");
        }catch (IOException e){
            System.out.println("Error starting the server: " + e.getMessage());
        }

    }
}
