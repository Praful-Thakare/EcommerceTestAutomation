package tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FilterProductListPage;

public class FilterProductList_by_Price_High_to_Low  extends BaseTest{
	
	@Test
		public void filter_With_Price_High_to_Low() {
		
				FilterProductListPage fp=new FilterProductListPage(driver);
				                                      fp.filterOutOptions("Price (high to low)");
				                                      
				 String actualvalue=driver.findElement(By.xpath("//button[@id=\"add-to-cart-sauce-labs-bike-light\"]/preceding-sibling::div")).getText();
				System.out.println(actualvalue);
				 String expectedvalue="$9.99";
				                                      assertEquals(actualvalue, expectedvalue);
				                                      
			}
		
		 

		}
