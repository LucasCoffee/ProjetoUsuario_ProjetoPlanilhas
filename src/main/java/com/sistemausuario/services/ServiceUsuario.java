package com.sistemausuario.services;

import com.sistemausuario.interfaces.InterfaceService;
import com.sistemausuario.model.Usuario;
import com.sistemausuario.repositories.RepositoryUsuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Service;


@Service
public class ServiceUsuario extends InterfaceService<Usuario, String> {
    protected ServiceUsuario(RepositoryUsuario repository) {
        super(repository);
    }
}
