package base;

import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.Logger;
public class BaseTest {
    public static WebDriver driver;

 protected final   Logger logger=LogManager.getLogger(this.getClass())  ;
    		
    		@BeforeMethod(alwaysRun = true)
    public void setup() {
        WebDriverManager.chromedriver().setup();
        
        logger.info("Browser is launching");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://www.saucedemo.com/");
        
        
        
        By username = By.id("user-name");
         By password = By.id("password");
        By loginBtn   = By.id("login-button");
        
        logger.info("Login started");
        logger.info("Username enterning i.e. standard_user");
        driver.findElement(username).sendKeys("standard_user");
        logger.info("Username enterning i.e. secret_sauce");
        driver.findElement(password).sendKeys("secret_sauce");
        logger.info("Clicking on Login Button");
        driver.findElement(loginBtn).click(); 
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
        	logger.info("Closing Browser");
            driver.quit();
        }
    }
}
