package com.scm.smart_contact_manager.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.scm.smart_contact_manager.entities.Contact;
import com.scm.smart_contact_manager.entities.User;
import com.scm.smart_contact_manager.helper.ResourceNotFoundException;
import com.scm.smart_contact_manager.repositories.ContactRepo;
import com.scm.smart_contact_manager.services.ContactServices;

import lombok.var;

@Service
public class ContactServiceImpl implements ContactServices{


   @Autowired
    private ContactRepo contactRepo;

    @Override
    public void delete(int id) {
        
        var contact=contactRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("contact not found with this id"+ id));
        contactRepo.delete(contact);
    }

        
    

    @Override
    public List<Contact> getAll() {
        // TODO Auto-generated method stub
        return contactRepo.findAll();
    }

    @Override
    public Contact getById(int id) {
        // TODO Auto-generated method stub
        return contactRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("contact not found with this id"+ id));
    }

    @Override
    public List<Contact> getByUserId(int id) {
        // TODO Auto-generated method stub
        return contactRepo.findByUserId(id);
    }

    @Override
    public Contact save(Contact contact) {
        // TODO Auto-generated method stub
        return contactRepo.save(contact);
    }

    @Override
    public List<Contact> search(String name, String email, String phone) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Contact update(Contact contact) {
        // TODO Auto-generated method stub
        return null;
    }




    @Override
    public Page<Contact> getByUser(User user,int page,int size,String sortBy,String direction) {
        // TODO Auto-generated method stub

         Sort sort=direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();

        var pageable=PageRequest.of(page, size,sort);


        return contactRepo.findByUser(user,pageable);
    }

}
