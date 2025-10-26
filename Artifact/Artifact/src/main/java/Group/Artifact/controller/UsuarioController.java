package Group.Artifact.controller;

import Group.Artifact.model.Usuario;
import Group.Artifact.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/usuarios") // Todos os métodos aqui começarão com /usuarios
public class UsuarioController {

    @Autowired // Injeta o repositório automaticamente
    private UsuarioRepository usuarioRepository;

    @PostMapping // Mapeia para requisições POST em /usuarios
    public Usuario criarUsuario(@RequestBody Usuario usuario) {
        // @RequestBody pega o JSON enviado e transforma em objeto Usuario
        return usuarioRepository.save(usuario);
    }

    @GetMapping // Mapeia para requisições GET em /usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}