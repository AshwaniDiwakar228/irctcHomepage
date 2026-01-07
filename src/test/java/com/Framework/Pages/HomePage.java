package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	  WebDriver driver;
	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    @FindBy(xpath = "//div[@class='h_menu_drop_button hidden-xs']//i[@class='fa fa-align-justify']")
	    WebElement irctcLogo;
	    @FindBy(xpath = "//span[normalize-space()='Meals']")
	    WebElement trainsMenu;
	    @FindBy(xpath = "//label[normalize-space()='MORE']")
	    WebElement holidaysMenu;
	    @FindBy(xpath = "/html/body/app-root/app-home/div[1]/app-header/div[3]/p-sidebar/div/nav/ul/li[6]/ul/li[6]/ul/li[2]")
	    WebElement staysMenu;
	    public boolean isLogoDisplayed() {
	        return irctcLogo.isDisplayed();
	    }
	    public void clickTrainsMenu() {
	    	 holidaysMenu.click();
	    }
	/*    public void clickHolidaysMenu() {
	        trainsMenu.click();
	        }
	        */
	    
	   /* public void clickStaysMenu() {
	        staysMenu.click();
	    }*/

}
