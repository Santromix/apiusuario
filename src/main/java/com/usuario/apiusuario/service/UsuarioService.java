package com.usuario.apiusuario.service;

import com.usuario.apiusuario.dao.UsuarioDto;

import java.util.List;

public interface UsuarioService {
    List<UsuarioDto> obtenerUsuario();

    UsuarioDto guardarUsuario(UsuarioDto usuario);
}
