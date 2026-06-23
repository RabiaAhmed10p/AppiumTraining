package org.AppiumFrameWork.AppiumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCatalougePage extends AndroidActions {
AndroidDriver driver;
	
	public ProductCatalougePage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productAddCart")
	public List<WebElement> addToCartButton;

	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement gotoCart;
	
	
	
	public void addItemsToCartByIndex(int index) {
	addToCartButton.get(index).click();
	}
	
	
	public void gotoCart() {
		gotoCart.click();
		
	}

}
