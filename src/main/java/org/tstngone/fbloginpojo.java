package org.tstngone;




import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class fbloginpojo extends Baseclss
{
	
	//1.Non parameterized constructor
	//writing the class name and method name.
	//writefblogin ctrl space>>>constructor>>enter
	public fbloginpojo() {
		PageFactory.initElements(driver, this);
	}
		//2.store all web element as private. In the facebook login the user name, password and login are stored as private webelement.
		//normally web element find by webElement email= driver.findelement(by.id);
		@FindBy(xpath = "//input[@id='email']")
		private WebElement email;
		@FindBy(xpath = "//input[@type='password']")
		private WebElement password;
		@FindBy(name="login")
		private WebElement login;
		//3.getters to access the webelementside the class.€€bhj'\
		public WebElement getEmail() {
			return email;
		}
		
		public WebElement getPassword() {
			return password;
		}
		
		public WebElement getLogin() {
			return login;
		}
	
		}
	