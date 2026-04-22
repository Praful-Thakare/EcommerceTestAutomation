package tests;

import org.testng.Assert;
import org.testng.annotations.CustomAttribute;
import org.testng.annotations.Test;

import base.BaseTest;
import io.opentelemetry.api.logs.Logger;
import pages.AddToCart;

public class AddToCartTest extends BaseTest {

	

	@Test(groups = {"sanity"})
	
	public void addToCartTest() {
		
		AddToCart ad=new AddToCart(driver);
	
		ad.AddToCartPage();
		String actualprice=ad.getPrice();
		
		logger.info("Comparing value $29.99 with "+actualprice);
		Assert.assertEquals(actualprice, "$29.99");
		
	}
}
