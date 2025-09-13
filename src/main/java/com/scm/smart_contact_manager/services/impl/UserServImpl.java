package com.scm.smart_contact_manager.services.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.helper.AppConstant;
import com.scm.smart_contact_manager.helper.ResourceNotFoundException;
import com.scm.smart_contact_manager.repositories.UserRepo;
import com.scm.smart_contact_manager.services.UserServices;

@Service
public class UserServImpl implements UserServices{

       @Autowired
       private UserRepo ur;

       @Autowired
       private PasswordEncoder passwordEncoder;

      private Logger log=LoggerFactory.getLogger(this.getClass());

    @Override
    public User saveUser(User user) {
        
        user.setUpwd(passwordEncoder.encode(user.getUpwd()));

        user.setRoleList(List.of(AppConstant.ROLE_USER));
        log.info(user.getProvider().toString());
        return ur.save(user);
    
    }

    @Override
    public Optional<User> getUserById(int id) {
     
        return ur.findById(id);

    }

    @Override
    public Optional<User> updateUser(User user) {
       User user2= ur.findById(user.getUserId()).orElseThrow(()->new ResourceNotFoundException("No user found"));    
        user2.setUname(user.getUname());
        user2.setUemail(user.getUemail());
        user2.setRole(user.getRole());
        user2.setAbout(user.getAbout());
        user2.setProviderId(user.getProviderId());
        user2.setProvider(user.getProvider());
        user2.setProfile(user.getProfile());
        user2.setPhoneverify(user.isPhoneverify());
        user2.setEnable(user.isEnabled());
        user2.setEmailverify(user.isEmailverify());

        User s1=ur.save(user2);
        return Optional.ofNullable(s1);
        
    }

    @Override
    public void deleteUser(int id) {
       User user2= ur.findById(id).orElseThrow(()->new ResourceNotFoundException("No user found"));;
       
       ur.delete(user2);
    }

    @Override
    public boolean isUserExist(int id) {
       User user2=ur.findById(id).orElse(null);
       return user2!=null?true:false;    
    
    }

    @Override
    public boolean isUserExistByEmail(String email) {
       User user2=ur.findByUemail(email).orElse(null);
       return user2!=null?true:false; 
    }

    @Override
    public List<User> getAllUsers() {
        return ur.findAll();   
    }

    @Override
    public Optional<User> findByUemail(String email) {
         return ur.findByUemail(email);
    }
    
    @Override
public User getUserByUemail(String email) {
    return ur.findByUemail(email).orElse(null);
}
}
