package com.sistemausuario.services;

import com.sistemausuario.interfaces.InterfaceService;
import com.sistemausuario.model.Endereco;
import com.sistemausuario.repositories.RepositoryEndereco;
import org.springframework.stereotype.Service;

@Service
public class ServiceEndereco extends InterfaceService<Endereco, String> {
    public ServiceEndereco(RepositoryEndereco repository){
        super(repository);
    }
}
