package security.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import security.security.model.Note;

import java.util.List;


public interface NoteRepository extends JpaRepository<Note,Long> {
	List<Note> findByOwnerUsername(String ownerUsername);
}
