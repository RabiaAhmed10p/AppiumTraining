package org.AppiumFrameWork.AppiumFrameworkDesign;
import java.io.IOException;
import org.json.simple.parser.ParseException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class FillForm extends BaseTest {

		  @DataProvider(name = "formData")
		    public Object[][] getData() throws IOException, ParseException {
		        return DataReader.getFormData();
		    }
		    @Test(dataProvider = "formData")
		    public void fillForm(String name, String gender, String country) throws InterruptedException {
		        FormPage formPage = new FormPage(driver);
		        formPage.setNameField(name);       
		        formPage.setGender(gender);        
		        formPage.setCountry(country); 
		        Assert.assertEquals(formPage.getNameField(), name,
		            "Name mismatch! Expected: " + name);

		        Assert.assertEquals(formPage.getSelectedGender(), gender,
		            "Gender mismatch! Expected: " + gender);

		        Assert.assertEquals(formPage.getCountry(), country,
		            "Country mismatch! Expected: " + country);
		    
		        formPage.clickShopButton();
		       
		        
		   
		    }
		
	}


	


