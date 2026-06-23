  package org.AppiumFrameWork.AppiumFrameworkDesign;


import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class report {
	
	 private static ExtentReports extent;

	    public static ExtentReports getReportObject() {

	    	 if (extent == null) {
	    	        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
	    	                               .format(new Date());

	    	        String reportsFolder = System.getProperty("user.dir")
	    	                             + File.separator + "Reports";
	    	        File folder = new File(reportsFolder);
	    	        if (folder.exists()) {
	    	            for (File file : folder.listFiles()) {
	    	                if (file.getName().endsWith(".html") || file.getName().endsWith(".png")) {
	    	                    file.delete();
	    	                }
	    	            }
	    	        } else {
	    	            folder.mkdirs(); 
	    	        }

	    	        String path = reportsFolder + File.separator
	    	                    + "Report_" + timeStamp + ".html";

	    	        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	    	        reporter.config().setReportName("Automation Report");
	    	        reporter.config().setDocumentTitle("Test Result");

	    	        extent = new ExtentReports();
	    	        extent.attachReporter(reporter);
	    	        extent.setSystemInfo("Tester", "Rabia Ahmed");
	    	    }

	    	    return extent;
	    	}

	}

	
		
	

