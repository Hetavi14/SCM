package com.scm.smart_contact_manager.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.scm.smart_contact_manager.entities.User;

@Repository
public interface UserRepo  extends JpaRepository<User, Integer>{

    Optional<User> findByUemail(String email);
    User getUserByUemail(String email);

}
