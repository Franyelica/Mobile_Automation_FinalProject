package com.globant.mobile.screens;

import com.globant.mobile.utils.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class SwipeScreen extends BaseScreen {
    By btnSwipeBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"Swipe\")");
    By sldCardBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().description(\"card\").instance(0)");
    By txtCardTitleBy =  new AppiumBy.ByAndroidUIAutomator("new UiSelector().description(\"card\").instance(0)");
    By txtFounMeBy = new AppiumBy.ByAndroidUIAutomator("new UiSelector().text(\"You found me!!!\")");
    public SwipeScreen(AppiumDriver driver){
        super(driver);
    }

    public void goToSwipeSection(){
        WebElement btnSwipe = driver.findElement(btnSwipeBy);
        btnSwipe.click();
    }

    public List<WebElement> getCards(){
        return driver.findElements(sldCardBy);
    }

    public void swipeLeft(WebElement card){
        int startX = card.getLocation().getX() + (int)(card.getSize().getWidth()*0.8);
        int endX = card.getLocation().getX() + (int)(card.getSize().getWidth() * 0.2);
        int y = card.getLocation().getY() + (card.getSize().getHeight() / 2);

        swipe(startX, y, endX, y);
    }

    public void swipeRight(WebElement card){
        int startX = card.getLocation().getX() + (int) (card.getSize().getWidth() * 0.2);
        int endX = card.getLocation().getX() + (int) (card.getSize().getWidth() * 0.9);
        int y = card.getLocation().getY() + (card.getSize().getHeight() / 2);

        swipe(startX, y, endX, y);
    }

    public String getVisibleCardTitle(){
        return driver.findElement(txtCardTitleBy).getText();
    }
    public boolean isCardDisplayed(WebElement card){
        try {
            return card.isDisplayed();
        }catch (Exception e){
            return false;
        }
    }

    public void swipeUp(){
        int screenHeight = driver.manage().window().getSize().height;
        int screenWidth = driver.manage().window().getSize().width;

        int startX = screenWidth / 2;
        int startY = (int)(screenHeight * 0.9);
        int endY = (int) (screenHeight * 0.1);

        swipe(startX, startY, startX, endY);
    }

        public boolean scrollUntilFoundMe(int maxSwipe){
        for (int i=0; i<maxSwipe; i++){
            if (isFoundMeVisible()){
                return true;
            }
            swipeUp();
        }
        return false;
    }
    public boolean isFoundMeVisible(){
        try {
            return driver.findElement(txtFounMeBy).isDisplayed();
        } catch (Exception e){
            return false;
        }
    }
}