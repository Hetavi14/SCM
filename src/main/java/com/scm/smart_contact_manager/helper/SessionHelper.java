package com.scm.smart_contact_manager.helper;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.condition.RequestConditionHolder;

import jakarta.servlet.http.HttpSession;

@Component
public class SessionHelper {

    public static void removeMessage()
    {
        try
        {
              System.out.println("success");
              HttpSession hs=((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getSession();
       hs.removeAttribute("message");
        }
        catch(Exception e)
        {
            System.out.println("Error" + e);
            e.printStackTrace();
        }
       
    }
}
