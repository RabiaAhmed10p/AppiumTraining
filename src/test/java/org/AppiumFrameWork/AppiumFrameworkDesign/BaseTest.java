package org.AppiumFrameWork.AppiumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {

    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public static ExtentReports extent;
    public ExtentTest test;

    @BeforeSuite
    public void startService() {
        service = new AppiumServiceBuilder()
            .withAppiumJS(new File("C:\\Users\\rabia.ahmed\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
            .withIPAddress("127.0.0.1")
            .usingPort(4723)
            .build();
        service.start();
        extent = report.getReportObject();
    }

    @BeforeMethod(alwaysRun = true) 
    public void setUpTest(Method method) throws MalformedURLException, URISyntaxException {
        test = extent.createTest(method.getName());

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("AndroidEmulator");
        options.setApp("C:\\Users\\rabia.ahmed\\eclipse-workspace\\AndroidAutomation\\src\\test\\java\\resources\\General-Store.apk");
        
        driver = new AndroidDriver(
            new URI("http://127.0.0.1:4723").toURL(), options
        );
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       
    }

    @AfterMethod(alwaysRun = true) 
    public void tearDown(ITestResult result) throws IOException, InterruptedException {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = getScreenShotPath(result.getName(), driver);
            test.fail(result.getThrowable());
            test.fail("Test Failed", MediaEntityBuilder
                    .createScreenCaptureFromPath(screenshotPath).build());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed ✓");
        }

        if (driver != null) {
            driver.quit();
            Thread.sleep(5000); 
        }
    }
    

    @AfterSuite
    public void tearDownSuite() {
        extent.flush();
        if (service != null) {
            service.stop();
        }
    }

    public void longPressGesture(WebElement ele) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(),
                        "duration", 2000));
    }

    public void swipeGesture(WebElement ele, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
                ImmutableMap.of(
                        "elementId", ((RemoteWebElement) ele).getId(),
                        "direction", direction,
                        "percent", 0.75));
    }

    public void dragAndDropGesture(WebElement source) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture",
                ImmutableMap.of(
                        "elementId", ((RemoteWebElement) source).getId(),
                        "endX", 619,
                        "endY", 560));
    }

    public String getScreenShotPath(String testCaseName, AppiumDriver driver)
            throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
        String destPath = System.getProperty("user.dir") + File.separator
                + "Reports" + File.separator
                + testCaseName + "_"
                + System.currentTimeMillis() + ".png";
        FileUtils.copyFile(source, new File(destPath));
        return destPath;
    }

    public Double getFormattedAmount(String amount) {
        return Double.parseDouble(amount.substring(1));
    }
}