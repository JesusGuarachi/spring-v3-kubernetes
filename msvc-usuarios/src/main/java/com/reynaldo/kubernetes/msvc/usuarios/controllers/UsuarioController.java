package com.reynaldo.kubernetes.msvc.usuarios.controllers;

import com.reynaldo.kubernetes.msvc.usuarios.models.entitty.Usuario;
import com.reynaldo.kubernetes.msvc.usuarios.services.UsuarioService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/usuarios")
@AllArgsConstructor
public class UsuarioController {
    private final UsuarioService service;

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        service.crear(usuario);
        return usuario;
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("id")
    public Usuario actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {

        service.actualizar(id, usuario);
        return usuario;
    }


    @DeleteMapping
    public void eliminar(Long id) {
        service.eliminar(id);
    }
}
