package macelo.araujo.com.PetCare.service;

import macelo.araujo.com.PetCare.model.Vacina;
import macelo.araujo.com.PetCare.repository.VacinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacinaService {
    private final VacinaRepository vacinaRepository;

    public VacinaService(VacinaRepository vacinaRepository) {
        this.vacinaRepository = vacinaRepository;
    }

    public List<Vacina> listarTodas() {
        return vacinaRepository.findAll();
    }

    public Vacina salvar(Vacina vacina) {
        return vacinaRepository.save(vacina);
    }
}
