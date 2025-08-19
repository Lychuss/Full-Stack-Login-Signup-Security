package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.WebsiteService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.Model.Token;
import com.example.demo.Model.User;
import com.example.demo.Model.UserDTO;


@RestController
@RequiredArgsConstructor
@RequestMapping(path= "api/webcom")
public class WebsiteController {

    private final WebsiteService service;

    @PostMapping("/auth/signup")
    public ResponseEntity<String> signUp(@RequestBody User user) {
        if(service.signUp(user)){
            return ResponseEntity.ok("You have sign up!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping("/auth/login")        
    public ResponseEntity<Token> login(@RequestBody User user){
            Token token = service.login(user);
            if(token != null){
                return ResponseEntity.ok(token);
            }
            return ResponseEntity.ok(token);
        }

    @PostMapping("/welcome")
    public ResponseEntity<UserDTO> welcome(@RequestBody Token token){
        return ResponseEntity.ok(service.getEmail(token));
    }
    
}
