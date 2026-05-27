package stepDefinitions;

import pages.HomePage;
import pages.addDeletePage;
import pages.DropdownPage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import base.baseClass;
import io.cucumber.java.en.*;
import org.junit.Assert;
import utility.utility;

public class stepDefinitions {
	
	HomePage homepage=new HomePage(baseClass.driver);
	DropdownPage dropdownPage=new DropdownPage(baseClass.driver);
	addDeletePage adddeletepage=new addDeletePage(baseClass.driver);

    @Given("the user is on the internet herokuapp homepage")
    public void userOnHomepage() {
    	homepage.navigateToHomePage();
        System.out.println("Opened: https://the-internet.herokuapp.com/");
    }

    @When("the user clicks on the Dropdown link")
    public void clickDropdownLink() {
    	try {
        homepage.clickDropDownLink();
        System.out.println("Clicked on Dropdown link");
    	}catch(Exception e) {
    		Assert.fail("User is not able to click on dropdown"+e);
    	}
    	
    }

    @Then("the dropdown page should be displayed")
    public void dropdownPageDisplayed() throws InterruptedException {
        String heading=dropdownPage.getPageHeading();
        Assert.assertTrue("Dropdown page not displayed", heading.equals("Dropdown List"));
        System.out.println("Dropdown page loaded successfully");
        Thread.sleep(5000);
    }
    @When("the user selects Option 1 from the dropdown")
    public void userSelectsOption() {
        dropdownPage.selectByVisibleText();
    }
    
    @Then("the selected option should be {string}")
    public void verifySelectedOption(String expectedOption) throws InterruptedException {
        String actualOption = dropdownPage.getSelectedOption();
        Assert.assertEquals("Option not selected correctly", expectedOption, actualOption);
        System.out.println("Verified selected option: " + actualOption);
        Thread.sleep(3000);
    }
    @When("the user clicks on AddRemove link")
    public void clickaddDeleteLink() throws InterruptedException {
    	homepage.clickAddDeleteLink();
    	System.out.println("Clicked on Add Delete Link");
    	Thread.sleep(3000);
    }
    
    @Then("the AddDelete page should be displayed")
    public void addDeletePageDisplayed() throws InterruptedException {
    	String heading=adddeletepage.getPageHeading();
    	Assert.assertTrue("AddDelete page not displayed", heading.equals("Add/Remove Elements"));
        System.out.println("AddDelete page loaded successfully");
        Thread.sleep(3000);
    }
    
    @Then("Click on Add link")
    public void clickAddButton() throws InterruptedException {
    	adddeletepage.clickAdd();
    	System.out.println("Button Added");
    	Thread.sleep(3000);
    }
    
    @Then("Verify Delete button is reflected")
    public void deleteButtonPresent() throws InterruptedException {
    	String deleteButton=adddeletepage.getDeleteButton();
    	Assert.assertTrue("Delete Button is not Displayed", deleteButton.equals("Delete"));
    	System.out.println("Delete Button is present");
    	Thread.sleep(3000);
    }
    
    @Then("Verify two Delete button is present")
    public void twoDeletePresent() {
    	System.out.println(adddeletepage.getCountOfDeleteButton() + "Delete Page is Present");
    	
    }
    
    @Then("Delete all delete button")
    public void deleteAllDeleteButton() {
    	adddeletepage.allDelete();
    }
    
    @Then("Verify no Delete button is present")
    public void noDeleteButtonPresent() {
    	
    	Assert.assertFalse("Delete Button still Displayed", adddeletepage.elementvisible());
    	
    	
    }
}

