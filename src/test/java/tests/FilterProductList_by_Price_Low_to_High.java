package tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FilterProductListPage;

public class FilterProductList_by_Price_Low_to_High extends BaseTest {
	
	@Test(groups = {"sanity"})
		public void filter_with_price_Low_to_High() {
			
			FilterProductListPage fp =new FilterProductListPage(driver);
			
			fp.filterOutOptions("Price (low to high)");
			
			String actualvalue=driver.findElement(By.xpath("//button[@id=\"add-to-cart-sauce-labs-onesie\"]/preceding-sibling::div")).getText();
			String expectedvalue="$7.99";
			
			assertEquals(actualvalue, expectedvalue);
		}

}
