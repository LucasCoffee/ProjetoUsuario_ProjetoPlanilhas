package com.sistemausuario.interfaces;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public abstract class InterfaceService<T, ID>{

    protected final MongoRepository<T, ID> repository;
    protected InterfaceService(MongoRepository<T, ID> repository){
        this.repository = repository;
    }

    public List<T> findAll() { return repository.findAll(); }
    public T save(T entity) { return repository.save(entity); }
    public Optional<T> findById(ID id) { return repository.findById(id); }
    public void deleteById(ID id) { repository.deleteById(id); }

}
