package com.omrbranch.pages;

import org.base.NewBaseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class Loginpage extends NewBaseclass {
	
	@FindBy (id="email")

	private WebElement txtEmailId;
	
	@FindBy (id="pass")
	
	private WebElement txtPass;
	
	@FindBy (xpath ="//button[text()='Login']")
	
	private WebElement btnlogin;

	public WebElement getTxtEmailId() {
		return txtEmailId;
	}

	public WebElement getTxtPass() {
		return txtPass;
	}

	public WebElement getBtnlogin() {
		return btnlogin;
	}


	public Loginpage(String email,String Pass) {
		
		enterEmail(email);
        enterPassword();
        clickLogin();
		
		
	}

	private void clickLogin() {
		// TODO Auto-generated method stub
		
	}

	private void enterPassword() {
		// TODO Auto-generated method stub
		
	}

	private void enterEmail(String email) {
		// TODO Auto-generated method stub
		
	}
	
	

	enterEmail(email);
    enterPassword();
    clickLogin();
    System.out.println(email);
	
	
	
	
	
	
	

}
