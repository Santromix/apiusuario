package com.usuario.apiusuario.service;

import com.usuario.apiusuario.dao.Usuario;
import com.usuario.apiusuario.dao.UsuarioDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {
    private final Usuario usuario;

    @Override
    public List<UsuarioDto> obtenerUsuario() {
        return usuario.findAll();
    }

    @Override
    public UsuarioDto guardarUsuario(UsuarioDto usuarioDto) {
        return usuario.save(usuarioDto);
    }
}
