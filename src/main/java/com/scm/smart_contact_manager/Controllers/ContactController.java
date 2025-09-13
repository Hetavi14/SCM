package com.scm.smart_contact_manager.Controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.scm.smart_contact_manager.entities.Contact;
import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.forms.ContactForm;
import com.scm.smart_contact_manager.helper.AppConstant;
import com.scm.smart_contact_manager.helper.Helper;
import com.scm.smart_contact_manager.helper.Message;
import com.scm.smart_contact_manager.helper.MessageType;
import com.scm.smart_contact_manager.services.ContactServices;
import com.scm.smart_contact_manager.services.ImageService;
import com.scm.smart_contact_manager.services.UserServices;


import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;



@Controller
@RequestMapping("/user/contacts")
public class ContactController {

    private static final Logger logger = LoggerFactory.getLogger(ContactController.class);

    

    @Autowired
    private ContactServices cs;

    @Autowired
    private UserServices userServices;

    @Autowired
    private ContactServices contactServices;

    @Autowired
    private ImageService imageService;
 
    
    @RequestMapping("/add")
    public String addCntact(Model model)
    {
        ContactForm cf=new ContactForm();
        // cf.setName(("Hetavi Ajitbhai Mistry"));
        // cf.setFav(true);
        model.addAttribute("cf", cf);
        return "user/add_contact";
    }

    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public String saveContact(@Valid @ModelAttribute("cf") ContactForm cf,BindingResult br ,Authentication authentication,HttpSession hp)
    {
        if(br.hasErrors())
        {
            hp.setAttribute("message", Message.builder()
                                     . content("Please solve following error")
                                     . type(MessageType.red)
                                     .build());
            return "user/add_contact";
        }

          String username=Helper.getEmailOfLoggedInUser(authentication);
          User user= userServices.getUserByUemail(username);

          logger.info("File saved: {}" , cf.getPic().getOriginalFilename());

          String fileURL=imageService.uploadImage(cf.getPic());

          

        Contact con=new Contact();

        con.setName(cf.getName());
        con.setEmail(cf.getEmail());
        con.setPhone(cf.getPhone());
        con.setFav(cf.isFav());
        con.setAddress(cf.getAddress());
        con.setDescription(cf.getDescription());
        con.setUser(user);

         cs.save(con);

        System.out.println(cf);

       hp.setAttribute("message", Message.builder()
                                     . content("You have successfully added a new contact")
                                     . type(MessageType.green)
                                     .build());
        return "redirect:/user/contacts/add";
    }


    //View Contacts
    @RequestMapping
    public String viewContacts(
      @RequestParam(value="page",defaultValue = "0") int page,
      @RequestParam(value="size",defaultValue =AppConstant.PAGE_SIZE+ "") int size,
      @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
      @RequestParam(value="direction",defaultValue = "asc") String direction,Model model, Authentication authentication)
    {
       
      String username=Helper.getEmailOfLoggedInUser(authentication);
      User user=userServices.getUserByUemail(username);
     Page<Contact> pageContacts=contactServices.getByUser(user,page,size,sortBy,direction);
     model.addAttribute("pageContacts", pageContacts);
     model.addAttribute("pageSize", AppConstant.PAGE_SIZE);
        return "user/contacts";
    }

    @RequestMapping("/search")
    public String searchHandler(
        @RequestParam("field") String field,
        @RequestParam("keyword") String keyword
     )
    {
        logger.info("field {} keyword {}",field , keyword);
        return "user/search";
    }
}

