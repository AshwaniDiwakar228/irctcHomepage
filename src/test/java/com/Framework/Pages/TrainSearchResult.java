package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainSearchResult {
	WebDriver driver;
    public TrainSearchResult(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/app-home[1]/div[2]/div[1]/app-train-list[1]/div[4]/div[2]/div[3]/div[5]/div[3]/div[1]/app-train-avl-enq[1]/div[1]/div[1]/div[2]/div[1]/strong[1]/span[1]/span[1]")
    WebElement trainList;
    public boolean isTrainListDisplayed() {
        return trainList.isDisplayed();


}
}
