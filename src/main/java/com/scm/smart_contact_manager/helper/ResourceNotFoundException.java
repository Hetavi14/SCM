package com.scm.smart_contact_manager.helper;

public class ResourceNotFoundException extends RuntimeException{

    public  ResourceNotFoundException(String msg)
    {
        super(msg);
    }

    public  ResourceNotFoundException()
    {
        super("User Not found");
    }
     
}
