package com.browserstack.demo.service;

import com.browserstack.demo.config.WebDriverManager;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.util.Set;

/* Webserverice impl has the main logic for performing all the tasks like starting, stopping, getting url

 */
public class WebBrowserServiceImpl implements WebBrowserService {
    private final WebDriverManager webDriverManager;


    public WebBrowserServiceImpl(WebDriverManager webDriverManager){
        this.webDriverManager=webDriverManager;
    }

    /*Responsible for starting the browser and then getting the URL
     * */
    @Override
    public void startBrowser(String browser, String url) throws IOException {
        WebDriver driver=webDriverManager.getDriver(browser);
        driver.get(url);
    }

    /* Responsible for stopping the browser
     * */
    @Override
    public void stopBrowser(String browser) throws IOException {
        webDriverManager.quitdriver(browser);
    }
    /* Gets the current URL
     * */
    @Override
    public String getActiveUrl(String browser) throws IOException {
        WebDriver driver = webDriverManager.getDriver(browser);
        String originalTab = driver.getWindowHandle();
        Set<String> allTabs = driver.getWindowHandles();

        for (String tab : allTabs) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab); // Switch focus to the new tab
                break;
            }
        }
        return driver.getCurrentUrl();
    }

    @Override
    public void cleanupBrowser(String browser) throws IOException {
        WebDriver driver=webDriverManager.getDriver(browser);
        driver.manage().deleteAllCookies();
        //webDriverManager.quitdriver(browser);
    }

}
