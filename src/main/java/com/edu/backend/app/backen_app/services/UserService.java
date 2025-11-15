    package com.edu.backend.app.backen_app.services;

import java.util.List;
import java.util.Optional;

import com.edu.backend.app.backen_app.models.entities.Usuario;

public interface UserService {
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    Usuario save(Usuario user);
    void deleteById(Long id);

}
