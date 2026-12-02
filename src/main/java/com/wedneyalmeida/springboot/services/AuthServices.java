package com.wedneyalmeida.springboot.services;

import com.wedneyalmeida.springboot.data.dto.security.AccountCredentialsDTO;
import com.wedneyalmeida.springboot.data.dto.security.TokenDTO;
import com.wedneyalmeida.springboot.repository.UserRepository;
import com.wedneyalmeida.springboot.security.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthServices {

    private AuthenticationManager authenticationManager;

    private JwtTokenProvider tokenProvider;

    private UserRepository repository;

    public ResponseEntity<TokenDTO> singIn(AccountCredentialsDTO credentials){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        credentials.getUsername(),
                        credentials.getPassword()
                )
        );

        var user = repository.findByUsername(credentials.getUsername());
        if (user == null) {
            throw new UsernameNotFoundException("Username " + credentials.getUsername() + " not found");
        }

        var token = tokenProvider.createAccessToken(
                credentials.getUsername(),
                user.getRoles()
        );

        return ResponseEntity.ok(token);
    }

}
