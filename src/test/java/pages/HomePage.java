package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

	WebDriver driver;
	
	private By dropDownLink=By.linkText("Dropdown");
	private By addDeleteLink=By.linkText("Add/Remove Elements");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void navigateToHomePage() {
		driver.get("https://the-internet.herokuapp.com/");
		System.out.println("Navigated to Home Page");
	}
	
	public void clickDropDownLink() {
		driver.findElement(dropDownLink).click();
		System.out.println("Clicked on Dropdown Link");
	}
	
	public void clickAddDeleteLink() {
		driver.findElement(addDeleteLink).click();
		System.out.println("Clicked on AddDelete Link");
	}
	
}
