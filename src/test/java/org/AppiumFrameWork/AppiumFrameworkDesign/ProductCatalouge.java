package org.AppiumFrameWork.AppiumFrameworkDesign;
import java.io.IOException;

import org.json.simple.parser.ParseException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProductCatalouge extends BaseTest {
	
	  @DataProvider(name = "singleFormData")
	  public Object[][] getData() throws IOException, ParseException {
	      Object[][] allData = DataReader.getFormData();
	      return new Object[][] { allData[0] };
	    }
	    @Test(dataProvider = "singleFormData")
	
	    public void fillForm(String name, String gender, String country) throws InterruptedException {
	    	  FormPage formPage = new FormPage(driver);
	    	  
		      formPage.setNameField(name);       
		      formPage.setGender(gender);        
		      formPage.setCountry(country); 
			  formPage.clickShopButton();
			  ProductCatalougePage catalougePage = new ProductCatalougePage(driver);
			  catalougePage.addItemsToCartByIndex(0);
			  catalougePage.addItemsToCartByIndex(1);
			  catalougePage.gotoCart();
			
		
	
		}
}

