package com.globant.mobile.tests;

import com.globant.mobile.screens.HomeScreen;
import com.globant.mobile.screens.LoginScreen;
import com.globant.mobile.screens.SignupScreen;
import com.globant.mobile.utils.BaseTest;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test
    public void testBottomMenuNavigation(){
        AppiumDriver driver = this.driver;
        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.goToWebView();
        Assert.assertTrue(homeScreen.isWebViewDisplayed(), "WebView was not displayed");
        homeScreen.goToLogin();
        Assert.assertTrue(homeScreen.isLoginDisplayed(), "Login was not displayed");
        homeScreen.goToForms();
        Assert.assertTrue(homeScreen.isFormDisplayed(), "Forms was not displayed");
        homeScreen.goToSwipe();
        Assert.assertTrue(homeScreen.isSwipeDisplayed(), "Swipe was not displayed");
        homeScreen.goToDrag();
        Assert.assertTrue(homeScreen.isDragDisplayed(), "Drag was not displayed");
        driver.navigate().back();
    }
}
