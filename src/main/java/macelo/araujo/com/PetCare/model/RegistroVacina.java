package macelo.araujo.com.PetCare.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Table(name = "registros")
@Entity(name = "Registro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class RegistroVacina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Pet pet;

    @ManyToOne
    private Vacina vacina;

    private LocalDate dataAplicacao;
    private LocalDate proximaDose;
    private String observacao;
}
