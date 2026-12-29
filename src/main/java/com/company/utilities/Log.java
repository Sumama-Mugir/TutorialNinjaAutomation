package com.company.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//This class will help us obtain a Logger wherever we need it.
public class Log
{
	public static Logger getLogger()
	{
		return LogManager.getLogger();
	}
}
