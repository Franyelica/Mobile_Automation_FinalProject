package com.globant.mobile.screens;

import com.globant.mobile.utils.BaseScreen;
import com.globant.mobile.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HomeScreen extends BaseScreen {

    //MENU
    By btnWebViewBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Webview\")");
    By btnLoginBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Login\")");
    By btnFormsBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Forms\")");
    By btnSwipeBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Swipe\")");
    By btnDragBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Drag\")");

    //Main element of each section
    By webViewTitle = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Webview\")");
    By loginInput = new AppiumBy.ByAccessibilityId("input-email");
    By formsInput = new AppiumBy.ByAccessibilityId("text-input");
    By swipeCard = new AppiumBy.ByAndroidUIAutomator("new UiSelector().description(\"card\").instance(0)");
    By dragItem = new AppiumBy.ByAccessibilityId("Drag-drop-screen");

    public HomeScreen(AppiumDriver driver){
        super(driver);
    }

    //Navigatio
    public void goToWebView(){
        WebElement btnWebView = driver.findElement(btnWebViewBy);
        btnWebView.click();
    }

    public void goToLogin(){
        WebElement btnLogin = driver.findElement(btnLoginBy);
        btnLogin.click();
    }

    public void goToForms(){
        WebElement btnForms = driver.findElement(btnFormsBy);
        btnForms.click();
    }

    public void goToSwipe(){
        WebElement btnSwipe = driver.findElement(btnSwipeBy);
        btnSwipe.click();
    }

    public void goToDrag(){
        WebElement btnDrag = driver.findElement(btnDragBy);
        btnDrag.click();
    }

    //Validations
    public boolean isWebViewDisplayed(){
        return find(webViewTitle).isDisplayed();
    }

    public boolean isLoginDisplayed(){
        return find(loginInput).isDisplayed();
    }

    public boolean isFormDisplayed(){
        return find(formsInput).isDisplayed();
    }

    public boolean isSwipeDisplayed(){
        return find(swipeCard).isDisplayed();
    }

    public boolean isDragDisplayed(){
        return find(dragItem).isDisplayed();
    }
}