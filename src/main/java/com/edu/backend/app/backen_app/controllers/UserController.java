package com.edu.backend.app.backen_app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edu.backend.app.backen_app.models.entities.Usuario;
import com.edu.backend.app.backen_app.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    public List<Usuario> getAllUsers() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public Usuario getUserById(Long id) {
        return userService.findById(id).orElseThrow();
    }
    

}
