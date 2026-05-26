package com.franmauriz.exceptions.appexceptions.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.franmauriz.exceptions.appexceptions.models.domain.User;

@Service
public class UserServiceImpl implements UserService{

    private List<User> users;

    public UserServiceImpl(){
        this.users = new ArrayList<>();
        users.add(new User("pepe","fabela",1L));
        users.add(new User("maria","coco",2L));
        users.add(new User("cabildo","palma",3L));
        users.add(new User("armario","ikea",4L));
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public Optional<User> findById(Long Id) {
        User user = null;
        for (User u : users) {
            if (u.getId().equals(Id)){
                user=u;
                break;
            }
        }
        return Optional.ofNullable(user);
    }

}
