package macelo.araujo.com.PetCare.service;

import macelo.araujo.com.PetCare.model.RegistroVacina;
import macelo.araujo.com.PetCare.repository.RegistroVacinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistroVacinaService {

    private final RegistroVacinaRepository registroVacinaRepository;

    public RegistroVacinaService(RegistroVacinaRepository registroVacinaRepository) {
        this.registroVacinaRepository = registroVacinaRepository;
    }

    public List<RegistroVacina> listarTodos() {
        return registroVacinaRepository.findAll();
    }

    public RegistroVacina salvar(RegistroVacina registroVacina) {
        return registroVacinaRepository.save(registroVacina);
    }
}
