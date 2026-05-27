package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {
	WebDriver driver;
	
	private By pageHeading=By.xpath("//h3[text()='Dropdown List']");
	private By dropdownList=By.id("dropdown");
	
	public DropdownPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getPageHeading() {
		return driver.findElement(pageHeading).getText();
	}
	
	public void selectByVisibleText() {
		WebElement dropdown=driver.findElement(dropdownList);
		Select select=new Select(dropdown);
		WebElement optionText=driver.findElement(By.xpath("//option[text()='Option 1']"));
		select.selectByVisibleText("Option 1");
		
	}
	
	public String getSelectedOption() {
		WebElement dropdown=driver.findElement(dropdownList);
		Select select=new Select(dropdown);
		return select.getFirstSelectedOption().getText();
	}

}
