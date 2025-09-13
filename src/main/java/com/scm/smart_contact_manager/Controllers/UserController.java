package com.scm.smart_contact_manager.Controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.helper.*;
import com.scm.smart_contact_manager.helper.ResourceNotFoundException;
import com.scm.smart_contact_manager.services.UserServices;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserServices us;
    private Logger logger=LoggerFactory.getLogger(UserController.class);

    

    //user dashboard
    @RequestMapping(value="/dashboard")
    public String userDashboard()
    {
        return "user/dashboard";
    }

    @RequestMapping(value="/profile")
    public String userProfile(Model model, Authentication authentication)
    {
        
        return "user/profile";
    }

}
