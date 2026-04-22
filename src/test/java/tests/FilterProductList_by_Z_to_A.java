package tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FilterProductListPage;

public class FilterProductList_by_Z_to_A extends BaseTest{

	@Test
	public void filter_with_Z_to_A() {
		
		FilterProductListPage fp=new FilterProductListPage(driver);
		
		fp.filterOutOptions("Name (Z to A)");
		String expectedtext="Test.allTheThings() T-Shirt (Red)";
		String actualtext=driver.findElement(By.xpath("//a[@id=\"item_3_title_link\"]/div")).getText();
		
		assertEquals(actualtext, expectedtext);
	}
}
