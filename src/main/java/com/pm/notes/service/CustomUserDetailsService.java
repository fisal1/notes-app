package com.pm.notes.service;

import com.pm.notes.entity.User;
import com.pm.notes.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Loading user by username: " + username);
        User user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        System.out.println("Found user: " + user.getUserName());
        return new org.springframework.security.core.userdetails.User(
                user.getUserName(),
                user.getPassword(), // password must be set in User entity
                true, true, true, true, // accountNonExpired, accountNonLocked, credentialsNonExpired, enabled
                new ArrayList<>() // no authorities/roles needed
        );
    }
}
