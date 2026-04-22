package utilities;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class TestListner  implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
	
		System.out.println("Test is start");
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("Test is Successfull");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
	
		String method_Name=result.getName();
		System.out.println("MMMMM  "+method_Name);
		String ClassName=result.getTestClass().getRealClass().getSimpleName();
		System.out.println("CCCCC  "+ClassName);
		String fileName= method_Name+" "+ClassName;
		System.out.println("Test is Failed"+result.getName());
		
		ScreenshotTake sTake=new ScreenshotTake(BaseTest.driver);
		
	                            	sTake.takeScreenshot(fileName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		

		System.out.println("Test is Skipped"+result.getName());
	}

	
}
