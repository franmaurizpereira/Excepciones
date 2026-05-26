package com.franmauriz.exceptions.appexceptions.services;

import java.util.List;
import com.franmauriz.exceptions.appexceptions.models.domain.User;

public interface UserService {

    List<User> findAll();
    User findById(Long Id);

}
