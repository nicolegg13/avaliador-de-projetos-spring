package br.csi.avaliador_de_projetos.service;

import br.csi.avaliador_de_projetos.model.aluno.Aluno;
import br.csi.avaliador_de_projetos.model.aluno.AlunoRepository;
import br.csi.avaliador_de_projetos.model.projeto.Projeto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository repository;
    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public void salvar(Aluno aluno) {
        this.repository.save(aluno);
    }

    public List<Aluno> listar() {
        return this.repository.findAll();
    }

    public Aluno getAluno(Long id) {
        return this.repository.findById(id).get();
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }
    /** para atualizar uma entidade do banco precisa pegar a referencia desta
     * entidade e atualizar com os dados que vieram por parametro
     * o save(...) detecta que esse recurso ja existe no banco de dados pela
     * busca por id assim ao executar o sabe com id ele faz um UPDATE     * */

    public void atualizar(Aluno aluno) {
        Aluno a = this.repository.getReferenceById(aluno.getId());
        a.setNome(aluno.getNome());
        a.setEmail(aluno.getEmail());
        a.setMatricula(aluno.getMatricula());
        a.setEndereco(aluno.getEndereco());
        this.repository.save(a);
    }

//    public void atualizarUUID(Aluno aluno) {
//        Aluno a = this.repository.findAlunoByUuid(aluno.getUuid());
//        a.setMatricula(aluno.getMatricula());
//    }

    public String atribuirProjeto(Long idAluno, Projeto projeto) {
        Aluno aluno = this.repository.getReferenceById(idAluno);
        aluno.setProjeto(projeto);
        return "Projeto atribuído com sucesso!";
    }

}
