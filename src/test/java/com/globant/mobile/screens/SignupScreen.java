package com.globant.mobile.screens;

import com.globant.mobile.utils.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SignupScreen extends BaseScreen {

    By btnLoginBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Login\")");
    By btnSignUpTabBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Sign up\")");
    By txtInputEmail = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Email\")");
    By txtInputPassword = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Password\")");
    By txtConfirmPasswordInput = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Confirm password\")");
    By btnSignUp = new AppiumBy.ByAndroidUIAutomator("new UiSelector().description(\"button-SIGN UP\")");
    //By successMessage = By.id("com.wdiodemoapp:id/success");

    public SignupScreen(AppiumDriver driver){
        super(driver);
    }

    public void goToLogin(){
        WebElement btnLogin = driver.findElement(btnLoginBy);
        btnLogin.click();
    }

    public void goToSignUpTab(){
        WebElement btnSignUpTab = driver.findElement(btnSignUpTabBy);
        btnSignUpTab.click();
    }

    public void signUp(String email, String password){
        type(txtInputEmail, email);
        type(txtInputPassword, password);
        type(txtConfirmPasswordInput, password);
        click(btnSignUp);
    }


//    public boolean isSignUpSuccessful(){
//        return find(successMessage).isDisplayed();
//    }
}
