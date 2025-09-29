package br.csi.avaliador_de_projetos;

import br.csi.avaliador_de_projetos.model.aluno.Aluno;
import br.csi.avaliador_de_projetos.model.aluno.AlunoRepository;
import br.csi.avaliador_de_projetos.model.aluno.Endereco;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@OpenAPIDefinition(
		//parametros
		info = @Info(
				title = "API Avaliador de projetos",
				version = "1.0",
				description = "documentação da API Avaliador de projetos",
				contact = @Contact(name = "Suporte", email = "suporte@exemplo")
		)
)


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
