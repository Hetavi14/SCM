package com.scm.smart_contact_manager.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.forms.UserForm;
import com.scm.smart_contact_manager.helper.Message;
import com.scm.smart_contact_manager.helper.MessageType;
import com.scm.smart_contact_manager.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;



@Controller
public class PageController {

    @Autowired
    private UserServices ser;

    @RequestMapping("/")
    public String index()
    {
       return "redirect:/home";   
    }
    
    @RequestMapping("/home")
    public String home()
    {
        System.out.println("Home page working..");
        return "home";
    }

    @RequestMapping("/about")
    public String about()
    {
        System.out.println("about page working..");
        return "about";
    }

    @RequestMapping("/services")
    public String servicese()
    {
        System.out.println("services page working..");
        return "services";
    }

   @GetMapping("/contact")
   public String contact()
    {
        System.out.println("contact page working..");
        return "contact";
    }

    @RequestMapping("/login")
   public String login()
    {
        System.out.println("login page working..");
        return "login";
    }

    @GetMapping("/sign")
   public String sign(Model m)
    {
         UserForm u=new UserForm();
        /* u.setUname("Hetavi");
        u.setUemail("hhh@gamil.com"); */
       m.addAttribute("userData", u); 
        System.out.println("Sign UP page working..");
        return "sign";
    }
   // @ModelAttribute UserForm uForm,

    // @RequestMapping(value="/do-register" , method = RequestMethod.POST)
    @PostMapping("/do-register")
    public String register(@Valid @ModelAttribute("userData") UserForm userData,BindingResult br, HttpSession session)
    {
        System.out.println("Sign up successfully");
        System.out.println(userData);

        if(br.hasErrors())
        {
            return "sign";
        }

        // User us=User.builder()
        // .uname(uForm.getUname())
        // .uemail(uForm.getUemail())
        // .upwd(uForm.getUpwd())
        // .profile("@{'Images/userPic.png'}")
        // .build();

        User u1=new User();
        u1.setUname(userData.getUname());
        u1.setUemail(userData.getUemail());
        u1.setUpwd(userData.getUpwd());
        // u.setEnable(true);
        u1.setProfile("@{'Images/userPic.png'}");
        User savedUser=ser.saveUser(u1);
        System.out.println("User saved... "+ u1 );

        Message msg=Message.builder().content("Registration succesfully completed..").type(MessageType.green).build();

        // Mesaages msg=Mesaages.builder().content("Registration succesfully..").type(MessageType.green).build();
        
        session.setAttribute("message", msg);

    
        return "redirect:/sign";
    }
}
