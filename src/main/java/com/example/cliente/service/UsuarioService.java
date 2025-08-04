package com.example.cliente.service;

import com.example.cliente.entity.Usuario;

import java.util.Optional;

public interface UsuarioService {
    Optional<Usuario> buscarPorUsername(String username);
    Usuario guardarUsuario(Usuario usuario);
}
