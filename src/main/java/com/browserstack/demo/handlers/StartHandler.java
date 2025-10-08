package com.browserstack.demo.handlers;

import com.browserstack.demo.service.WebBrowserService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class StartHandler  implements HttpHandler {
    private final WebBrowserService webBrowserService;

    public StartHandler(WebBrowserService webBrowserService) {
        this.webBrowserService = webBrowserService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Map<String,String> params=queryToMap(exchange.getRequestURI().getQuery());
        String browser= params.get("browser");
        String url=params.get("url");
        webBrowserService.startBrowser(browser,url);
        String response="Browser started successfully";
        exchange.sendResponseHeaders(200,response.length());
        OutputStream os=exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }

    private Map<String, String> queryToMap(String query) {
        Map<String, String> res=new HashMap<>();
        if(query==null) return res;
        for(String param: query.split("&")){
            String[] value=param.split("=");
            if(value.length>1){
                res.put(value[0],value[1]);
            }else {
                res.put(value[0],"");
            }
        }
        return res;
    }
}
