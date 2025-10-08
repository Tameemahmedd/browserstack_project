package com.browserstack.demo.service;

import java.io.IOException;

public interface WebBrowserService {

    void startBrowser(String browser, String url) throws IOException;
    void stopBrowser(String browser) throws IOException;
    String getActiveUrl(String browser) throws IOException;
    void cleanupBrowser(String browser) throws IOException;
}
