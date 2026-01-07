package com.Framework.TestCase;

import org.testng.annotations.Test;

import com.Framework.Base.BaseClass;
import com.Framework.Pages.TrainSearchPage;

import utility.Helper;

public class TrainSearchTest extends BaseClass{
	 @Test
	    public void trainSearchUsingExcelData() throws Exception {
	        String from = excel.getStringData("TrainData", 0, 0);
	        String to = excel.getStringData("TrainData", 0, 1);
	        TrainSearchPage search = new TrainSearchPage(driver);
	        search.searchTrain(from, to);
	        Helper.capturedScreenShot(driver,"ss");
}
}
