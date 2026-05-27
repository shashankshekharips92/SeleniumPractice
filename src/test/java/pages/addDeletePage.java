package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class addDeletePage {
	WebDriver driver;
	
	private By pageHeading=By.xpath("//h3[text()='Add/Remove Elements']");
	private By addButton=By.xpath("//button[text()='Add Element']");
	private  By deleteButton=By.xpath("//button[text()='Delete']");
	private By allDeleteButton=By.xpath("//div[@id='elements']/button");
	
	public addDeletePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getPageHeading() {
		return driver.findElement(pageHeading).getText();
	}
	
	public void clickAdd() {
		driver.findElement(addButton).click();
	}
	public String getDeleteButton() {
		return driver.findElement(deleteButton).getText();
	}
	
	public int getCountOfDeleteButton() {
		List<WebElement> delBt=driver.findElements(deleteButton);
		return delBt.size();
	}
	public void clickDelete() {
		driver.findElement(deleteButton).click();
	}
	public void allDelete() {
		List<WebElement> delBtns=new ArrayList<>();
		delBtns=driver.findElements(allDeleteButton);
		for(WebElement dlBt : delBtns) {
			dlBt.click();
		}
		
	}
	
	public boolean elementvisible() {
		
		List<WebElement> el=driver.findElements(deleteButton);
		if(el.size()==0)
		{
			return false;
		}else
		{
			return true;
		}
	}

}
