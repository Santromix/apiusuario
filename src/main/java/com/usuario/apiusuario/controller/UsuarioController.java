package com.usuario.apiusuario.controller;

import com.usuario.apiusuario.dao.UsuarioDto;
import com.usuario.apiusuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/obtenerUsuario")
    private List<UsuarioDto> obtenerUsuario(){
         return usuarioService.obtenerUsuario();
    }

    @PostMapping("/crearUsuario")
    private UsuarioDto crearUsuario(@RequestBody UsuarioDto usuarioDto){
        return usuarioService.guardarUsuario(usuarioDto);
    }
}
