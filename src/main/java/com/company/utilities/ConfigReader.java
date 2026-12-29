package com.company.utilities;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class ConfigReader 
{
	private static Properties properties;
	
	//Load Configuration File
	public static void loadConfig()
	{
		try 
		{
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
			
			properties = new Properties();
			properties.load(fis);
			
			fis.close();
		}
		catch (IOException e) 
		{
			throw new RuntimeException("Unable to load Config.properties file",e);
		}
	}
	
	//Get Configuration Values
	public static String getProperty(String key)
	{
		if(properties==null)
		{
			loadConfig();
		}
		
		return properties.getProperty(key);
	}
}
