package com.franmauriz.exceptions.appexceptions.services;

import java.util.List;

import org.apache.catalina.User;

public interface UserService {

    List<com.franmauriz.exceptions.appexceptions.models.domain.User> findAll();
    com.franmauriz.exceptions.appexceptions.models.domain.User findbyId(Long Id);

}
