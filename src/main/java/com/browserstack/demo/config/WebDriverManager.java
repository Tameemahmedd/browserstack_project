package com.browserstack.demo.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.util.HashMap;
import java.util.Map;

public class WebDriverManager {

    private final Map<String, WebDriver> drivers=new HashMap<>();

    //get driver for the respective browser
    public WebDriver getDriver(String browser){
        if(!drivers.containsKey(browser.toLowerCase())){
            WebDriver driver;
            switch(browser.toLowerCase()){
                case "firefox":
                    driver=new FirefoxDriver();
                    break;
                case "safari":
                    driver=new SafariDriver();
                    break;
                case "chrome":
                default:
                    driver=new ChromeDriver();
                    break;
            }
            drivers.put(browser.toLowerCase(),driver);
        }
        return drivers.get(browser.toLowerCase());
    }


    //quit driver
        public void quitdriver(String browser){
        if(drivers.containsKey(browser)){
            drivers.get(browser.toLowerCase()).quit(); // for quiting the driver
            drivers.remove(browser.toLowerCase());// once we quit the driver remove it from the map.
        }
        }

        public boolean isDriverActive(String browser){
        return drivers.containsKey(browser.toLowerCase());
        }
}
