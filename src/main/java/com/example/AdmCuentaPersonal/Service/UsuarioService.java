package com.example.AdmCuentaPersonal.Service;

import com.example.AdmCuentaPersonal.Entity.Usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface UsuarioService extends JpaRepository<Usuario, Integer> {

}
