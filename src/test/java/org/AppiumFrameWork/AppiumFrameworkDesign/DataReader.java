package org.AppiumFrameWork.AppiumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class DataReader {
	public static Object[][] getFormData() throws IOException, ParseException {

		String path = System.getProperty("user.dir")
	            + File.separator + "src"
	            + File.separator + "test"
	            + File.separator + "java"
	            + File.separator + "AppiumFramework"   
	            + File.separator + "testData"           
	            + File.separator + "formData.json";
       
        JSONParser parser = new JSONParser();
        JSONArray array = (JSONArray) parser.parse(new FileReader(path));

        Object[][] data = new Object[array.size()][3];

        for (int i = 0; i < array.size(); i++) {
            JSONObject obj = (JSONObject) array.get(i);
            data[i][0] = obj.get("name");
            data[i][1] = obj.get("gender");
            data[i][2] = obj.get("country");
        }

        return data;
    }

}
