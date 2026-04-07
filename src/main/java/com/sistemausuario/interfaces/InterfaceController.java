package com.sistemausuario.interfaces;

import com.sistemausuario.services.ServiceUsuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public abstract class InterfaceController<T, ID>{

    protected final InterfaceService<T, ID> service;

    protected InterfaceController(InterfaceService<T, ID> service){
        this.service = service;
    }

    @GetMapping()
    public List<T> getAll() { return service.findAll(); }

    @PostMapping
    public T create(@RequestBody T entity) {
        try{
            System.out.println("Entidade recebida: " + entity);
            return service.save(entity);
        }catch (Exception e){
            System.err.println("Mensagem detalhada da 8080: " + e.getMessage());
        }

        return service.save(entity);

    }



    @GetMapping("/{id}")
    public ResponseEntity<T> getById(@PathVariable ID id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
