package br.csi.avaliador_de_projetos.model.aluno;

import br.csi.avaliador_de_projetos.model.projeto.Projeto;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.aspectj.bridge.IMessage;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "alunos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @UuidGenerator
    private UUID uuid;

    @NotBlank
    private String nome;

    @NonNull
    @Size(max = 8, message = "Matricula ate 8 caracteres")
    private String matricula;

    @NonNull
    @Email(message = "Email invalido")
    private String email;

    @Embedded
    @NonNull
    private Endereco endereco;

//    http://localhost:8080/avaliador-de-projetos/aluno/2/atribuir-projeto
    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}) //1 aluno tem 1 projeto, 1 projeto em varios alunos
    @JoinColumn(name = "idprojeto")
    private Projeto projeto;

}
