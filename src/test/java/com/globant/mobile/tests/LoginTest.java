package com.globant.mobile.tests;

import com.globant.mobile.screens.LoginScreen;
import com.globant.mobile.utils.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccessful(){
        LoginScreen loginScreen = new LoginScreen(driver);

        loginScreen.goToLogin();
        loginScreen.goToLoginTab();

        loginScreen.login("testuser@example.com", "Password123!");
    }
}
