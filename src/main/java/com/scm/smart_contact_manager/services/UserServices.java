package com.scm.smart_contact_manager.services;

import java.util.List;
import java.util.Optional;

import com.scm.smart_contact_manager.entities.User;

public interface UserServices {

    User saveUser(User user);
    Optional<User> getUserById(int id);
    Optional<User> updateUser(User user);
    void deleteUser(int id);
    boolean isUserExist(int id);
    boolean isUserExistByEmail(String email);
    Optional<User> findByUemail(String email);
    List<User> getAllUsers();
    User getUserByUemail(String email);

}
