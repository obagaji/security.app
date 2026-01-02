package com.seurity.app.repo;

import com.seurity.app.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRerpository extends JpaRepository<UserEntity,Long> {
    UserEntity findByUsername(String username);
}
