package com.univest.task_tracker.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.univest.task_tracker.domain.User;
import com.univest.task_tracker.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {//our CoustomerDetailsService uses userDetailsServ

    private final UserRepository userRepository;//this is used to tell spring that we will need userrepo i=object

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;//constructor recieves and stores userRepo object
    }

    @Override//we usingitfromuserdetailsservicetofindusername
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username)//find it and throw this exception if it is not here
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return new CustomUserDetails(user);
    }
}