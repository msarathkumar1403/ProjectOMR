package com.omrbranch.pages;

import java.awt.AWTException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
    PageFactory.initElements(driver, this);
}
	@FindBy(id="email")
	private WebElement txtuserName;
	
	@FindBy(id="pass")
	private WebElement txtpassword;
	
	@FindBy(xpath="//button[@value='login']")
	private WebElement btnLogin;
	
	@FindBy(id="errorMessage")
	private WebElement errloginmessage;
    
	public WebElement getErrloginmessage() {
		return errloginmessage;
	}
	public WebElement getTxtuserName() {
		return txtuserName;
	}

	public WebElement getTxtpassword() {
		return txtpassword;
	}

	public WebElement getBtnLogin() {
		return btnLogin;
	}
	public void login(String UserName,String password) {
		elementSendKeys(txtuserName, UserName);
		elementSendKeys(txtpassword, password);
		elementClick(btnLogin);
	}
	public void loginKey(String UserName,String password) throws AWTException {
		elementSendKeys(txtuserName, UserName);
		elementSendKeys(txtpassword, password);
		enterKey();
		
	}
	public String getErrorMessageText() {
		String textLogin = getElementText(btnLogin);
		return textLogin;

	}
	
	
	

}
