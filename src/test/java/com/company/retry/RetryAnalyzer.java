package com.company.retry;

import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.company.utilities.Log;

public class RetryAnalyzer implements IRetryAnalyzer
{
	private int retryCount = 0;
	
	private static final int maxRetryCount = 2;
	
	private static final Logger logger = Log.getLogger();
	
	@Override
	public boolean retry(ITestResult result) 
	{
		if(retryCount<maxRetryCount)
		{
			retryCount++;
			
			logger.warn("Retrying Test: "+result.getName()+" | Retry Attempt: "+retryCount+" of "+maxRetryCount);
			
			result.setAttribute("retry", true);
			
			return true;
		}
		
		result.setAttribute("retry", false);
		
		logger.error("Maximum retry attempts reached for Test: "+result.getName());
		
		return false;
	}

}
