package com.gallego.modelo_mvc.service;

import org.springframework.stereotype.Service;

import com.gallego.modelo_mvc.model.Usuario;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    private final List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {
        usuarios.add(new Usuario(1L, "Camilo", "camilo@gmail.com"));
        usuarios.add(new Usuario(2L, "Juan", "juan@gmail.com"));
    }

    public List<Usuario> listar() {
        return usuarios;
    }

    public void guardar(Usuario usuario) {
        usuario.setId((long) (usuarios.size() + 1));
        usuarios.add(usuario);
    }

    public void eliminar(Long id) {
        usuarios.removeIf(usuario -> usuario.getId().equals(id));
    }
}