package com.sistemausuario.controllers;

import com.sistemausuario.interfaces.InterfaceController;
import com.sistemausuario.interfaces.InterfaceService;
import com.sistemausuario.model.Endereco;
import com.sistemausuario.services.ServiceEndereco;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/endereco")
public class ControllerEndereco extends InterfaceController<Endereco, String> {
    public ControllerEndereco(ServiceEndereco serviceEndereco){
        super(serviceEndereco);
    }

}
    