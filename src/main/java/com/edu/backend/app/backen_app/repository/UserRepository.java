package com.edu.backend.app.backen_app.repository;

import org.springframework.data.repository.CrudRepository;

import com.edu.backend.app.backen_app.models.entities.Usuario;

public interface UserRepository extends CrudRepository<Usuario, Long> {
    Usuario findByUsername(String username);

}
