package org.AppiumFrameWork.AppiumFrameworkDesign;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listeners implements ITestListener{
	ExtentTest test;
	ExtentReports extent = report.getReportObject();
	
	public void onTestStart(ITestResult result){
		
	 test= extent.createTest(result.getMethod().getMethodName());
		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test.log(Status.PASS, "The Test Pass");
		
	}
	public void onTestFailure(ITestResult result) {
		test.fail(result.getThrowable());
		
	}
	public void onTestSkipped(ITestResult result) {
		
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}
	public void onTestFailedWithTimeout(ITestResult result) {
	}	
	public void onStart(ITestContext context) {
		
	}
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
