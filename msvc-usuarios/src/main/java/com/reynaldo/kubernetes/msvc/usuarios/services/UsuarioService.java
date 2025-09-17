package com.reynaldo.kubernetes.msvc.usuarios.services;


import com.reynaldo.kubernetes.msvc.usuarios.models.entitty.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario crear(Usuario usuario);

    List<Usuario> listar();
   Usuario buscarPorId(Long id);

    Usuario actualizar(Long id, Usuario usuario);

    void eliminar(Long id);
}
