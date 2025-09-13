package com.scm.smart_contact_manager.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.scm.smart_contact_manager.repositories.UserRepo;

@Service
public class SecurityCustomerUserDetailsService  implements UserDetailsService {

    @Autowired
    private UserRepo userRepo; 

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated method stub

        return userRepo.findByUemail(username).orElseThrow(()->new UsernameNotFoundException("User Not Found with this email" + username));
       
    }

}
