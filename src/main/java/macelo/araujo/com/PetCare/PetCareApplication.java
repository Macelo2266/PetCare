package macelo.araujo.com.PetCare;


import macelo.araujo.com.PetCare.principal.Principal;
import macelo.araujo.com.PetCare.repository.PetRepository;
import macelo.araujo.com.PetCare.repository.RegistroVacinaRepository;
import macelo.araujo.com.PetCare.repository.VacinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PetCareApplication implements CommandLineRunner {
	@Autowired
	private PetRepository petRepository;
	@Autowired
	private VacinaRepository vacinaRepository;
	@Autowired
	private RegistroVacinaRepository registroVacinaRepository;

	public static void main(String[] args) {
		SpringApplication.run(PetCareApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(petRepository, vacinaRepository, registroVacinaRepository );
		principal.exibeMenu();

	}

}
