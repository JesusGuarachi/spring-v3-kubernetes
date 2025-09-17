package com.reynaldo.kubernetes.msvc.usuarios.services.impl;

import com.reynaldo.kubernetes.msvc.usuarios.models.entitty.Usuario;
import com.reynaldo.kubernetes.msvc.usuarios.repositories.UsuarioRepository;
import com.reynaldo.kubernetes.msvc.usuarios.services.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository repository;
    @Override
    public Usuario crear(Usuario usuario) {

        repository.save(usuario);
        return usuario;
    }

    @Override
    public List<Usuario> listar() {
        return repository.findAll();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        Usuario usuario = repository.findById(id).orElseThrow();
        return usuario;
    }

    @Override
    public Usuario actualizar(Long id, Usuario usuario) {

        repository.save(usuario);
        return usuario;
    }

    @Override
    public void eliminar(Long id) {
       repository.deleteById(id);
    }
}
