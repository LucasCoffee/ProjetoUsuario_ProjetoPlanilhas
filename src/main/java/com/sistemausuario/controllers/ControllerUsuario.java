package com.sistemausuario.controllers;

import com.sistemausuario.interfaces.InterfaceController;
import com.sistemausuario.model.Usuario;
import com.sistemausuario.services.ServiceUsuario;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:8080", allowCredentials = "false")

@RestController
@RequestMapping("/api/v1/usuario")
public class ControllerUsuario extends InterfaceController<Usuario, String> {
    public ControllerUsuario(ServiceUsuario serviceUsuario)
    {
        super(serviceUsuario);
    }
}
