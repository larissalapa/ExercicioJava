package br.com.fiap.cd.controller;


import br.com.fiap.cd.entities.Usuario;
import br.com.fiap.cd.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Controller
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public void gravarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvarUsuario(usuario);
    }
}
