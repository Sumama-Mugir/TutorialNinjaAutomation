package com.company.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager 
{
	private static ExtentReports extent;

	public static ExtentReports getInstance()
	{
		if(extent == null)
		{
			String reportPath = System.getProperty("user.dir")+"/reports/ExtentReport.html";

			ExtentSparkReporter sparkReporter= new ExtentSparkReporter(reportPath);

			sparkReporter.config().setDocumentTitle("Automation Test Report");
			sparkReporter.config().setReportName("Tutorial Ninja Automation Results");

			extent = new ExtentReports();

			extent.attachReporter(sparkReporter);

			extent.setSystemInfo("Project Name", "Tutorial Ninja Automation");

			extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
			
			extent.setSystemInfo("Testing Framework", "TestNg");
			
			extent.setSystemInfo("Programming Language", "Java");
		}

		return extent;
	}

}
