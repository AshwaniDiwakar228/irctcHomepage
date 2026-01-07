package com.Framework.TestCase;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Framework.Pages.HomePage;

public class HomePageTest {
	public WebDriver driver;
	@Test
    public void verifyHomePage() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "IRCTC Logo not displayed");
    }

}
