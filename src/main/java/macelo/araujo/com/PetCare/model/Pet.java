package macelo.araujo.com.PetCare.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Table(name = "pets")
@Entity(name = "Pet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String especie;
    private String raca;
    private String sexo;
    private Integer idade;
    private String cor;
    private Integer peso;
    private LocalDate dataNascimento;
    private String tutorNome;
    private String tutorContato;
}
