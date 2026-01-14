package org.example.taskmanager.Security;

import org.example.taskmanager.Entity.Users;
import org.example.taskmanager.Exceptions.UserNotFound;
import org.example.taskmanager.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user=userRepo.findByEmail(email).orElseThrow(
                ()->new UserNotFound(String.format("User with email: %s is not found",email)))  ;
        Set<String> roles=new HashSet<>();
        roles.add("ROLE_ADMIN");
        return new User(user.getEmail(), user.getPassword(), userAuthorities(roles));

    }

    public Collection<? extends GrantedAuthority> userAuthorities(Set<String> roles){
        return roles.stream().map(role->new SimpleGrantedAuthority(role)
                ).collect(Collectors.toList());
    }

}
