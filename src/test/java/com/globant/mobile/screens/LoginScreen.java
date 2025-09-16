package com.globant.mobile.screens;

import com.globant.mobile.utils.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {

    By btnLoginBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Login\")");
    By btnLoginTabBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Login\").instance(0)");
    By txtEmailInput = new AppiumBy.ByAccessibilityId("input-email");
    By txtPasswordInput = new AppiumBy.ByAccessibilityId("input-password");
    By btnLogin = new AppiumBy.ByAndroidUIAutomator("new UiSelector().description(\"button-LOGIN\")");
    //By loginSuccessBanner =  By.id("com.wdiodemoapp:id/success");

    public LoginScreen(AppiumDriver driver){
        super(driver);
    }

    public void goToLogin(){
        WebElement btnLogin = driver.findElement(btnLoginBy);
        btnLogin.click();
    }

    public void goToLoginTab(){
        WebElement btnLoginTab = driver.findElement(btnLoginTabBy);
        btnLoginTab.click();
    }

    public void login(String email, String password){
        type(txtEmailInput, email);
        type(txtPasswordInput, password);
        click(btnLogin);
    }

//    public boolean isLoggedIn(){
//        return find(loginSuccessBanner).isDisplayed();
//    }

}
