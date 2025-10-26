package Group.Artifact.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Group.Artifact.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}