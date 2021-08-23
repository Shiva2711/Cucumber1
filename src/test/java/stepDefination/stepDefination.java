package stepDefination;


import cucumber.api.PendingException;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.And;
import cucumber.api.junit.Cucumber;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

@RunWith(Cucumber.class)
public class stepDefination {
	
	WebDriver driver;

	
    @Given("^User is on landing page$")
    public void user_is_on_landing_page() throws Throwable {
    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\rshiv\\git\\RummyBaaziProject\\lib\\chromedriver.exe");
    	driver = new ChromeDriver();
    	driver.get("https://www.rummybaazi.com/");
        System.out.println("Landing Page loaded");
    }

    @When("^user login to aplication with \"([^\"]*)\" & \"([^\"]*)\"$")
    public void user_login_to_aplication_with_something_something(String username, String password) throws Throwable {
    	
    	WebElement Login = driver.findElement(By.className("loginbtn"));
    	Login.click();
    	
    	WebElement username1 = driver.findElement(By.id("getusername"));
    	username1.sendKeys(username);
    	
    	WebElement password1 = driver.findElement(By.id("getpassword"));
    	password1.sendKeys(password);
    	
        System.out.println(username);
        System.out.println(password);
        
        WebElement submit = driver.findElement(By.id("loginSubmit"));
        submit.click();
    }


    @Then("^Homepage is populated$")
    public void homepage_is_populated() throws Throwable {
        System.out.println("Home Page is Displayed");
        driver.getTitle();    
        
    }

	
	/*
	 * @And("^Cards displayed is \"([^\"]*)\"$") public void
	 * cards_displayed_is_something(String strArg1) throws Throwable {
	 * System.out.println(strArg1); }
	 */
	  
	  @And("User quit the browser")
	  public void user_quit_the_browser() {
		  driver.quit();
	  }
	 
}