package utilities;

import java.io.File;
import java.util.logging.FileHandler;

import javax.naming.spi.DirStateFactory.Result;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotTake {

	WebDriver driver;
	
	public ScreenshotTake(WebDriver driver) {
		
		this.driver=driver;
	}
	
	
	public void takeScreenshot(String fileName) {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File fs=ts.getScreenshotAs(OutputType.FILE);
		
		String path = System.getProperty("user.dir") + "/screenshots/";
		new File(path).mkdirs();
		File file=new File(path+ fileName+System.currentTimeMillis()+".png");
		
		try {
			org.openqa.selenium.io.FileHandler.copy(fs, file);
			System.out.println("ScreenShot is taken");
		} catch (Exception e) {
			System.out.println("Screenshot not taken"+e.getStackTrace());
		}
		
		
	}
	
}
