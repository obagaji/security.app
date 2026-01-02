package com.seurity.app.service;

import com.seurity.app.entity.UserEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserEntityServiceTest {

    @Autowired
    UserEntityService userEntityService;

    @Test
    void addUser() {
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail("musa@example.com");
        userEntity.setPassword("strongpassword");
        userEntity.setUsername("obagaji");
        userEntity.setRoles("user admin");
        UserEntity newUser =userEntityService.addUser(userEntity);
        assertSame(newUser, userEntity);
    }
}