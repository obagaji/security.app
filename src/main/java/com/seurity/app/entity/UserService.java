package com.seurity.app.entity;

import com.seurity.app.repo.UserRerpository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    UserRerpository userRerpository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println( userRerpository.findByUsername(username).getPassword());
        return new UserClass( userRerpository.findByUsername(username));
    }
}
