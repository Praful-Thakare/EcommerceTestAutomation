package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FilterProductListPage {

	private WebDriver driver;
	
	
	
	public FilterProductListPage(WebDriver driver) {
		this.driver=driver;
		
	}

	
	public void filterOutOptions(String text) {
		WebElement click_filter_icon=driver.findElement(By.xpath("//select[@class=\"product_sort_container\"]"));
		Select s =new Select(click_filter_icon);
		
		s.selectByVisibleText(text);
		
		
		
	}
}
