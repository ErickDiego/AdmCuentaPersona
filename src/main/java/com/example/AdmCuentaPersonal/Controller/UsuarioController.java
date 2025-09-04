package com.example.AdmCuentaPersonal.Controller;

import com.example.AdmCuentaPersonal.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService _usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService){
        this._usuarioService = usuarioService;
    }


    @GetMapping("")
    public String  saludoDesdeUsuario(){
        return "Hola mundo";
    }
}
