package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AddToCart {

	private static final Logger log = LogManager.getLogger(AddToCart.class);
	
	protected WebDriver driver;
	
	
	private By click_product=By.xpath("//a[@id=\"item_4_title_link\"]/div");
	private By click_addcart=By.xpath("//button[@id=\"add-to-cart\"]");
	private By click_cart_symbol=By.xpath("//div[@id=\"shopping_cart_container\"]/a");
	private By get_price =By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[2]/div");
	
	public AddToCart(WebDriver driver) {
		this.driver=driver;
	}
	
	public void AddToCartPage() {
		log.info("Clicking on product");
		driver.findElement(click_product).click();
		log.info("Adding product to Cart");
		driver.findElement(click_addcart).click();
		log.info("Clicking on Cart Symbol");
		driver.findElement(click_cart_symbol).click();
	
	}
	public String getPrice() {
		
		return
		driver.findElement(get_price).getText();
	}
}
