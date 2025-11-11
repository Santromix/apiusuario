package com.usuario.apiusuario.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface Usuario extends JpaRepository<UsuarioDto, Integer> {

    @Query("Select id from usuario")
    UsuarioDto getUsuario(int id);
}
