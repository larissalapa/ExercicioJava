package br.com.fiap.cd.services;

import br.com.fiap.cd.entities.Usuario;
import br.com.fiap.cd.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public void salvarUsuario(Usuario usuario){
        usuarioRepository.save(usuario);
    }
}
