package com.globant.mobile.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverFactory {
    private static AppiumDriver driver;

    public static AppiumDriver getDriver(){
            return driver;
    }

    public static AppiumDriver initDriver() throws MalformedURLException{
        if (driver != null) return driver;

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("emulator-5554")
                .setPlatformVersion("15")
                .setApp("C:/Users/Usuario/Desktop/Mobile_Automation_FinalProject/android.wdio.native.app.v1.0.8.apk")
                .setAppPackage("com.wdiodemoapp")
                .setAppActivity(".MainActivity");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//puede ser modificado en tiempo de ejecucion
        return driver;
    }

    public static void quitDriver(){
        if (driver != null){
            driver.quit();
            driver = null;
        }
    }
}
