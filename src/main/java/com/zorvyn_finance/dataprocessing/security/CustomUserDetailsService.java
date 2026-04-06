package com.zorvyn_finance.dataprocessing.security;

import com.zorvyn_finance.dataprocessing.repository.UserRepository;
import com.zorvyn_finance.dataprocessing.exception.CustomException;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(() -> new CustomException("Username/Email not Found"));
    }
}
