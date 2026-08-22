package com.univest.task_tracker.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.univest.task_tracker.domain.User;

public class CustomUserDetails implements UserDetails {//our class is implemting userDetails contract

    private final User user;//our application user object is in it

    public CustomUserDetails(User user) {
        this.user = user;//constructor recives our user object and uses it
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );//if user role=USER then ROLE_USER
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }
//these all get values from methods from user class
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {//these all return true as we assume account to be active
        return true;
    }
}