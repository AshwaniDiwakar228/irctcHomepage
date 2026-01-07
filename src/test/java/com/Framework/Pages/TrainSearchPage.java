package com.Framework.Pages;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainSearchPage {
	 WebDriver driver;
	    public TrainSearchPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    @FindBy(xpath = "//button[normalize-space()='OK']")
	    WebElement ok;
	    @FindBy(xpath = "//input[@aria-label='Enter From station. Input is Mandatory.']")
	    WebElement fromStation;
	    @FindBy(xpath = "//input[@aria-label='Enter To station. Input is Mandatory.']")
	    WebElement toStation;
	    @FindBy(xpath = "/html/body/app-root/app-home/div[2]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[6]/div/button")
	    WebElement searchBtn;
	    @FindBy(xpath = "//input[@class='ng-tns-c69-9 ui-inputtext ui-widget ui-state-default ui-corner-all ng-star-inserted']")
	    WebElement journeyDate;
	    public void searchTrain(String from, String to) throws Exception{
	    	ok.click();
	        fromStation.sendKeys(from);
	        toStation.sendKeys(to);
	      /*  journeyDate.click();
	    	journeyDate.sendKeys(Keys.CONTROL+"a");
	    //	journeyDate.sendKeys(date);
	    	journeyDate.sendKeys(Keys.ENTER);*/
	        searchBtn.click();
	    }
}
