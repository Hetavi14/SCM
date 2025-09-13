package com.scm.smart_contact_manager.Controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.services.UserServices;
import com.scm.smart_contact_manager.helper.Helper;


@ControllerAdvice
public class RootController {

private Logger logger=LoggerFactory.getLogger(this.getClass());

   @Autowired
    UserServices us;
    

    @ModelAttribute
    public void addLogedInUserInfp(Model model, Authentication authentication)
    {
        if(authentication==null)
        {
            return;
        }
        String username=Helper.getEmailOfLoggedInUser(authentication);
        logger.info("User logged in:" + username);

         User user=us.getUserByUemail(username);


        model.addAttribute("loggedUser", user);
    }

}
