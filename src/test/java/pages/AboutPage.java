package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AboutPage {

		private	WebDriver driver;
		
		private By clickondropdown= By.xpath("//button[@id=\"react-burger-menu-btn\"]");
		private By clickabout=By.xpath("//a[@id=\"about_sidebar_link\"]");
		
		public AboutPage(WebDriver driver) {
			this.driver=driver;
}
	
		public void about_page() {
			driver.findElement(clickondropdown).click();
			
			WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
			
			WebElement option=wait.until(ExpectedConditions.visibilityOfElementLocated(clickabout));
			
			option.click();
		}
	public String getTextFromAboutPage() {
		
		return driver.findElement(By.xpath("//h1[@class=\"MuiTypography-root MuiTypography-h1 css-sx6ycq\"]")).getText();
	}
		
}
