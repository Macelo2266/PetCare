package macelo.araujo.com.PetCare.model;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "vacinas")
@Entity(name = "Vacinas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Vacina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private String fabricante;
    private String especieAplicavel;
    private Integer intervaloDias;
}
