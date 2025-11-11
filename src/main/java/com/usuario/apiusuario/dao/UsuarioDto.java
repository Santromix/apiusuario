package com.usuario.apiusuario.dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Column;

@Getter
@Setter
@Entity
@Table(name = "usuario")
public class UsuarioDto {

    @Id
    private Integer id;

    private String nombre;

    private String apellido;
}
