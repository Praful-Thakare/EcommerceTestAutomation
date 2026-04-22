package tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AboutPage;


public class AboutTest extends BaseTest{

	
	@Test
	public void aboutTest() {
		
		AboutPage ap=new AboutPage(driver);
		
		ap.about_page();
		
		String Actualtext=ap.getTextFromAboutPage();
		
		String expectedText="The World's Only Full-Lifecycle AI-Quality Platform";
		
		assertEquals(Actualtext, expectedText);
	}
}
