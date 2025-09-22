package br.csi.avaliador_de_projetos;

import br.csi.avaliador_de_projetos.model.aluno.Aluno;
import br.csi.avaliador_de_projetos.model.aluno.AlunoRepository;
import br.csi.avaliador_de_projetos.model.aluno.Endereco;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AvaliadorDeProjetosApplication {
	public static void main(String[] args) {
		SpringApplication.run(AvaliadorDeProjetosApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner demo(AlunoRepository repository) {
//		return (args) -> {
//			Endereco en = new Endereco("1345", "Medianeira", "97010340", "11", "Santa Maria", "RS");
//
//			repository.save(new Aluno("Jose", "189344", "pietra@gmail.com", en));
//		};
//	}

}
