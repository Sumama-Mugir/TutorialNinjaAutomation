//package com.company.utilities;
//
//public class TestData 
//{
//	public static String generateNewEmail()
//	{
//		return "testuser" + System.currentTimeMillis() + "@gmail.com";
//	}
//} "When we don't use apache poi then we use this code in our program to generate email and in
// "RegisterTest.java" we will call this method like

package com.company.utilities;

import java.util.UUID;

public class TestData {

    public static String makeUniqueEmail(String email) {

        int atIndex = email.lastIndexOf("@");

        if (atIndex <= 0) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }

        String uniqueId = UUID.randomUUID().toString().substring(0, 8);

        return email.substring(0, atIndex)
                + "+" + uniqueId
                + email.substring(atIndex);

    }

}
