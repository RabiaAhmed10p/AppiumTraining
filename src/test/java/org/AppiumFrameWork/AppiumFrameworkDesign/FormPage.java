package org.AppiumFrameWork.AppiumFrameworkDesign;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.pagefactory.AppiumFieldDecorator; 
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class FormPage extends AndroidActions{
	AndroidDriver driver;
	
	public FormPage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleOption;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")
	private WebElement maleOption;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement clickCountryDropdown;
	
	@AndroidFindBy(uiAutomator="new UiScrollable(new UiSelector()).scrollIntoView(text(\"Aruba\")")
	private WebElement selectCountry;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	
	
	
	public void setNameField(String name) {
		nameField.sendKeys(name);
		driver.hideKeyboard();
	}
	
	public void setGender(String gender) {
		if (gender.contains("female"))
		femaleOption.click();
		else {
			maleOption.click();
		}
	}
		public void setCountry(String countryName) throws InterruptedException {
		    clickCountryDropdown.click();
		    scrollToText(countryName);
		    driver.findElement(By.xpath(
		        "//android.widget.TextView[@text= '" + countryName + "']"))
		        .click();
		}
	
	public void clickShopButton() {
		shopButton.click();
	}
	
	public String getNameField() {
	    PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	    return nameField.getAttribute("text");
	}

	public String getSelectedGender() {
	    PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	    if (femaleOption.getAttribute("checked").equals("true")) {
	        return "female";
	    }
	    return "male";
	}

	public String getCountry() {
	    PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	    return clickCountryDropdown.getText();
	}
}
