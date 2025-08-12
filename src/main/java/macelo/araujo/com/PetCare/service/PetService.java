package macelo.araujo.com.PetCare.service;

import macelo.araujo.com.PetCare.model.Pet;
import macelo.araujo.com.PetCare.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> listarTodos() {
        return petRepository.findAll();
    }

    public Pet salvar(Pet pet) {
        return petRepository.save(pet);
    }

}
