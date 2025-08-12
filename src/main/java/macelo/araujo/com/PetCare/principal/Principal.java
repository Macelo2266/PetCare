package macelo.araujo.com.PetCare.principal;


import macelo.araujo.com.PetCare.model.Pet;
import macelo.araujo.com.PetCare.model.RegistroVacina;
import macelo.araujo.com.PetCare.model.Vacina;
import macelo.araujo.com.PetCare.repository.PetRepository;
import macelo.araujo.com.PetCare.repository.RegistroVacinaRepository;
import macelo.araujo.com.PetCare.repository.VacinaRepository;
import macelo.araujo.com.PetCare.service.PetService;
import macelo.araujo.com.PetCare.service.RegistroVacinaService;
import macelo.araujo.com.PetCare.service.VacinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    private final Scanner scanner = new Scanner(System.in);
    private final PetService petService;
    private final VacinaService vacinaService;
    private final RegistroVacinaService registroVacinaService;

    @Autowired
    public Principal(PetRepository petService, VacinaRepository vacinaService, RegistroVacinaRepository registroVacinaService) {
       this.petService = new PetService(petService);
       this.vacinaService = new VacinaService(vacinaService);
       this.registroVacinaService = new RegistroVacinaService(registroVacinaService);
    }

    public void exibeMenu() {
        int opcao;
        do {
            System.out.println("""
                \n===== MENU PETCARE =====
                1 - Cadastrar Pet
                2 - Listar Pets
                3 - Cadastrar Vacina
                4 - Listar Vacinas
                5 - Registrar Vacinação
                6 - Listar Registros de Vacinação
                0 - Sair
                """);

            System.out.print("Escolha: \n");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> cadastrarPet();
                case 2 -> listarPets();
                case 3 -> cadastrarVacina();
                case 4 -> listarVacinas();
                case 5 -> registrarVacinacao();
                case 6 -> listarRegistros();
                case 0 -> {
                    System.out.println("Saindo...");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarPet() {
        Pet pet = new Pet();
        System.out.print("Nome do pet: ");
        pet.setNome(scanner.nextLine());
        System.out.print("Espécie: ");
        pet.setEspecie(scanner.nextLine());
        System.out.print("Raça: ");
        pet.setRaca(scanner.nextLine());
        System.out.print("Sexo: ");
        pet.setSexo(scanner.nextLine());
        System.out.print("Idade: ");
        pet.setIdade(Integer.parseInt(scanner.nextLine()));
        System.out.print("Cor: ");
        pet.setCor(scanner.nextLine());
        System.out.print("Peso: ");
        pet.setPeso(Integer.parseInt(scanner.nextLine()));
        System.out.print("Data de nascimento (DD/MM/AAAA): ");
        pet.setDataNascimento(LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.print("Nome do tutor: ");
        pet.setTutorNome(scanner.nextLine());
        System.out.print("Contato do tutor: ");
        pet.setTutorContato(scanner.nextLine());

        petService.salvar(pet);
        System.out.println("✅ Pet cadastrado!");
    }

    private void listarPets() {
        List<Pet> pets = petService.listarTodos();
        if (pets.isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
        } else {
            pets.forEach(p ->
                    System.out.printf("[%d] %s - %s (%s) Idade: %d Cor: %s Peso: %d Tutor: %s\n",
                            p.getId(), p.getNome(), p.getEspecie(),
                            p.getSexo(),p.getIdade(),
                            p.getCor(),p.getPeso(), p.getTutorNome())
            );
        }
    }

    private void cadastrarVacina() {
        Vacina vacina = new Vacina();
        System.out.print("Nome da vacina: ");
        vacina.setNome(scanner.nextLine());
        System.out.println("Descricao: ");
        vacina.setDescricao(scanner.nextLine());
        System.out.print("Fabricante: ");
        vacina.setFabricante(scanner.nextLine());
        System.out.println("EspecieAplicavel: ");
        vacina.setEspecieAplicavel(scanner.nextLine());
        System.out.print("Intervalo entre doses (dias): ");
        vacina.setIntervaloDias(Integer.parseInt(scanner.nextLine()));

        vacinaService.salvar(vacina);
        System.out.println("✅ Vacina cadastrada!");
    }

    private void listarVacinas() {
        List<Vacina> vacinas = vacinaService.listarTodas();
        if (vacinas.isEmpty()) {
            System.out.println("Nenhuma vacina cadastrada.");
        } else {
            vacinas.forEach(v ->
                    System.out.printf("[%d] %s - %s - %s - %s (%d dias)\n",
                            v.getId(), v.getNome(),
                            v.getDescricao(),v.getFabricante(),
                            v.getEspecieAplicavel(),v.getIntervaloDias())
            );
        }
    }

    private void registrarVacinacao() {
        listarPets();
        System.out.print("ID do pet: ");
        Long idPet = Long.parseLong(scanner.nextLine());

        listarVacinas();
        System.out.print("ID da vacina: ");
        Long idVacina = Long.parseLong(scanner.nextLine());

        RegistroVacina registro = new RegistroVacina();
        registro.setPet(petService.listarTodos().stream()
                .filter(p -> p.getId().equals(idPet))
                .findFirst().orElse(null));
        registro.setVacina(vacinaService.listarTodas().stream()
                .filter(v -> v.getId().equals(idVacina))
                .findFirst().orElse(null));

        registro.setDataAplicacao(LocalDate.now());
        registro.setProximaDose(LocalDate.now().plusDays(registro.getVacina().getIntervaloDias()));

        System.out.print("Observações: ");
        registro.setObservacao(scanner.nextLine());

        registroVacinaService.salvar(registro);
        System.out.println("✅ Registro de vacinação salvo!");
    }

    private void listarRegistros() {
        List<RegistroVacina> registros = registroVacinaService.listarTodos();
        if (registros.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            registros.forEach(r ->
                    System.out.printf("Pet: %s | Vacina: %s | Data: %s | Próxima: %s\n",
                            r.getPet().getNome(),
                            r.getVacina().getNome(),
                            r.getDataAplicacao(),
                            r.getProximaDose())
            );
        }
    }
}
