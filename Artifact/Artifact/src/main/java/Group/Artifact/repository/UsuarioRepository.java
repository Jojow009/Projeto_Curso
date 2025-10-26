package Group.Artifact.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Group.Artifact.model.Usuario;

// Extendemos JpaRepository, dizendo que é para a entidade Usuario e o ID é Long
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}