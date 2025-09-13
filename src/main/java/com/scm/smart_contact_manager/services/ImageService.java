package com.scm.smart_contact_manager.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


public interface ImageService {
    
    String uploadImage(MultipartFile picSer);
}
