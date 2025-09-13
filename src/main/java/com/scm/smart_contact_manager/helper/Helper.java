package com.scm.smart_contact_manager.helper;


import org.springframework.security.core.Authentication;

public class Helper {

    public static String getEmailOfLoggedInUser(Authentication authentication)
    {
        
        return authentication.getName();
    }

}
