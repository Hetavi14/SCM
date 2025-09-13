package com.scm.smart_contact_manager.services;

import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.scm.smart_contact_manager.entities.Contact;
import com.scm.smart_contact_manager.entities.User;


public interface ContactServices {

    Contact save(Contact contact);
    Contact update(Contact contact);
    List<Contact> getAll();
    Contact getById(int id);
    void delete(int id);
    List<Contact> search(String name,String email,String phone);
    List<Contact> getByUserId(int id);
    Page<Contact> getByUser(User user,int page,int size,String sortField,String sortDirection);

}
