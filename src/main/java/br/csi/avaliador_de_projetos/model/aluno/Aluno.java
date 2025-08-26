package br.csi.avaliador_de_projetos.model.aluno;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "alunos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @UuidGenerator
    private UUID uuid;
    @NonNull
    private String nome;
    @NonNull
    private String matricula;
    @NonNull
    private String email;
    @Embedded
    @NonNull
    private Endereco endereco;

//    public Aluno(String nome, String matricula, String email, Endereco endereco) {
//        this.nome = nome;
//        this.matricula = matricula;
//        this.email = email;
//        this.endereco = endereco;
//    }
}
