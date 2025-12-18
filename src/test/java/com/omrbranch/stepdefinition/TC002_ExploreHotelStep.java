package com.omrbranch.stepdefinition;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class TC002_ExploreHotelsStep extends BaseClass {

	public TC002_ExploreHotelsStep() {
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@data-testid='username']")
	private WebElement loginMsg;
	
	public WebElement getLoginMsg() {
		return loginMsg;
	}
	
	public String loginMsg() {
      String textLoginMsg = getElementText(getLoginMsg());
	  return textLoginMsg;
      
	}
	
}