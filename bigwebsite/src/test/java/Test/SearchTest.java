package Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.WebDriverFactory;
import page.HomePage;

public class SearchTest {

	 WebDriver driver;
	    HomePage homePage;   

	    @BeforeMethod
	    public void setup() {
	        driver = WebDriverFactory.getDriver();
	        homePage = new HomePage(driver);
	        driver.get("https://www.bigbasket.com/");
	    }

	    @Test
	    public void testProductSearchAndCart() throws InterruptedException 
	    {
	      
	        homePage.enterSearchTerm("carrot");
	        Thread.sleep(5000); 
	        homePage.pressEnter();
	        Thread.sleep(5000);

	        
	        homePage.scrollDown();
	        Thread.sleep(4000);

	    
	        homePage.selectPriceRange();
	        Thread.sleep(4000);

	       
	        homePage.waitForCarrotProduct();
	        Thread.sleep(4000);

	    
	        homePage.clickAddToCart();
	        Thread.sleep(4000);

	       
	        homePage.clickRemoveFromCart();
	        Thread.sleep(4000);
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
}
