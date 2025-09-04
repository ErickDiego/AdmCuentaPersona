package com.example.AdmCuentaPersonal.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pago")
public class PagoController {



    @GetMapping("")
    public String  saludoDesdeUsuario(){
        return "Hola mundo";
    }
}
