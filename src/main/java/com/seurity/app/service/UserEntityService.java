package com.seurity.app.service;

import com.seurity.app.entity.UserEntity;
import com.seurity.app.repo.UserRerpository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserEntityService {
    @Autowired
    private UserRerpository userRerpository;


    public UserEntity addUser(UserEntity entityUser)
    {
        return userRerpository.save(entityUser);
    }
}
