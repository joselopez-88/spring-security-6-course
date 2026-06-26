package com.developer.security01.security;

import java.util.Collections;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.developer.security01.repositories.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MyAuthenticationProvider implements AuthenticationProvider{

    private final PasswordEncoder passwordEncoder;
    private final CustomerRepository customerRepository;
    
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        final var username = authentication.getName();
        final var pwd = authentication.getCredentials().toString();
        final var customerDb = customerRepository.findByEmail(username);
        final var customer = customerDb.orElseThrow(()-> new BadCredentialsException("Invalid Credentials"));
        final var customerPwd = customer.getPassword();

        if(passwordEncoder.matches(pwd, customerPwd)){
            final var authorities = Collections.singletonList(new SimpleGrantedAuthority(customer.getRol()));
            return new UsernamePasswordAuthenticationToken(customer, customerPwd, authorities); 
        }

        throw new BadCredentialsException("Invalid Credentials");

    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
