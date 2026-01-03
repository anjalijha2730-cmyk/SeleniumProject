package com.Ecommerce.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class landingPage extends BaseClass {


	
	public landingPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(linkText= "Register")
	private WebElement registerLink;
	
	@FindBy(linkText= "Log in")
	private WebElement loginLink;
	
	@FindBy(linkText= "Log out")
	private WebElement logoutLink;
	
	
	@FindBy(xpath = "//a[text()='14.1-inch Laptop']/ancestor::div[@class='product-item']/descendant::input[@value='Add to cart']")
	private WebElement product;
	
	@FindBy(linkText = "Shopping cart")
	private WebElement ShoppingCartLink;
	
	public WebElement getShoppingCart() {
		return ShoppingCartLink;
		
	}

	public WebElement getProduct() {
		return product;
		
	}
	
	public WebElement getLogoutLink() {
		return logoutLink;
		
	}
    
	public WebElement getRegisterLink() {
		return registerLink;
	}
	
	public WebElement getLoginLink() {
		return loginLink;
	}
}
