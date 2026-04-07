package com.sistemausuario.repositories;

import com.sistemausuario.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RepositoryUsuario extends MongoRepository<Usuario, String> {

}
