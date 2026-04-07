package com.sistemausuario.repositories;

import com.sistemausuario.model.Endereco;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryEndereco extends MongoRepository<Endereco, String> {

}
