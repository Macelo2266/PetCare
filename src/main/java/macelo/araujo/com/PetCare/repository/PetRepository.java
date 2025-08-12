package macelo.araujo.com.PetCare.repository;

import macelo.araujo.com.PetCare.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PetRepository extends JpaRepository<Pet, Long> {
}
