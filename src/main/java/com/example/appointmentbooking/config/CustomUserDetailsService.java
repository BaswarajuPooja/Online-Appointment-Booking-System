package com.example.appointmentbooking.config;

import com.example.appointmentbooking.model.User;
import com.example.appointmentbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

/**
 * Custom UserDetailsService for Spring Security
 * Loads user details from the database for authentication
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findByEmail(email);
        
        if (user.isPresent()) {
            User appUser = user.get();
            Collection<GrantedAuthority> authorities = new ArrayList<>();
            
            // Add role-based authority
            if (appUser.getUserRole() != null) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + appUser.getUserRole().toUpperCase()));
            } else {
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            }
            
            return new org.springframework.security.core.userdetails.User(
                    appUser.getEmail(),
                    appUser.getPassword(),
                    appUser.getIsActive(),
                    true,
                    true,
                    true,
                    authorities
            );
        }
        
        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}
