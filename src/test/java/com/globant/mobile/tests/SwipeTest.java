package com.globant.mobile.tests;


import com.globant.mobile.screens.SwipeScreen;
import com.globant.mobile.utils.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class SwipeTest extends BaseTest {

    @Test
    public void testSwipeCards(){
        SwipeScreen swipeScreen = new SwipeScreen(driver);

        swipeScreen.goToSwipeSection();
        List<WebElement> cards = swipeScreen.getCards();
        Assert.assertFalse(cards.isEmpty(), "No cards were found in the Swipe section.");


        String firstCardTitle = swipeScreen.getVisibleCardTitle();
        swipeScreen.swipeLeft(cards.get(0));
        String newCardTitle = swipeScreen.getVisibleCardTitle();
        //Assert.assertNotEquals(firstCardTitle, newCardTitle, "the first card is still visible after swiping");


        String lastTitle = "";
        String currentTitle = swipeScreen.getVisibleCardTitle();
        for (int i=0; i<cards.size(); i++){
            lastTitle=currentTitle;
            swipeScreen.swipeLeft(cards.get(0));
            currentTitle = swipeScreen.getVisibleCardTitle();
        }
        Assert.assertEquals(lastTitle, currentTitle, "More than one card visible");

        boolean found = swipeScreen.scrollUntilFoundMe(10);
        Assert.assertTrue(found, "The text ‘You found me!!!’ was not found");

    }
}