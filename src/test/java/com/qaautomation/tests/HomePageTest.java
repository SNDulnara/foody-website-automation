package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomepageLoadsSuccessfully() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isHomepageLoaded(),
            "Foody.lk homepage did not load!"
        );

        System.out.println("Page Title: " + homePage.getPageTitle());
        System.out.println("Current URL: " + homePage.getCurrentUrl());
    }

    @Test
    public void verifyHomepageLogoIsDisplayed() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isLogoDisplayed(),
            "Softlogic Restaurants logo is not displayed!"
        );
    }

    @Test
    public void verifyBrandsHeadingIsDisplayed() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isBrandsHeadingDisplayed(),
            "Browse your favourite brands heading is not displayed!"
        );
    }

    @Test
    public void verifyOrderNowButtonIsDisplayed() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
            homePage.isOrderNowButtonDisplayed(),
            "Order Now button is not displayed!"
        );
    }
}
