package com.globant.mobile.tests;

import com.globant.mobile.screens.SignupScreen;
import com.globant.mobile.utils.BaseTest;
import com.globant.mobile.utils.TestUtils;
import org.testng.annotations.Test;

import java.util.Base64;

public class SignUpTest extends BaseTest {

    @Test
    public void testSignUpSeccessful(){
        SignupScreen signupScreen = new SignupScreen(driver);

        signupScreen.goToLogin();
        signupScreen.goToSignUpTab();

        String email = TestUtils.randomEmail();
        String password = "Password123!";

        signupScreen.signUp(email, password);
    }
}
