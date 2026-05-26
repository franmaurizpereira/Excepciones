package com.franmauriz.exceptions.appexceptions.services;

import java.util.List;
import java.util.Optional;

import com.franmauriz.exceptions.appexceptions.models.domain.User;

public interface UserService {

    List<User> findAll();
    Optional<User> findById(Long Id);

}
