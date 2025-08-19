package com.example.demo.Service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Token;
import com.example.demo.Model.User;
import com.example.demo.Model.UserDTO;
import com.example.demo.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WebsiteService {
    
    private final UserRepository repository;
    private final JwtService service;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;

    public boolean  signUp(User user){
        var users = User.builder()
                    .username(user.getUsername())
                    .password(encoder.encode(user.getPassword()))
                    .build();
        var check = repository.findUserByUsername(user.getUsername());
        if(!check.isPresent()){
            repository.save(users);
            return true;
        }
        return false;
    }

    public Token login(User user){
        try {
            manager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
            User check = repository.findUserByUsername(user.getUsername()).orElseThrow(
                () -> new UsernameNotFoundException("Incorret username!"));
            var token = service.generateToken(check);
            Token toks = new Token(token);
            return toks;
        } catch (BadCredentialsException e){
            return null;
        }
    }

    public UserDTO getEmail(Token token) {
        String email = service.extractUsername(token.getToken());
        User user = repository.findUserByUsername(email).get();
        UserDTO dto = new UserDTO(user.getUsername());
        return dto;
    }
}
