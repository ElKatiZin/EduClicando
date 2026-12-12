package com.EduClicando.EduClicando.Service;

import com.EduClicando.EduClicando.Controller.Aluno.AlunoRequestCreate;
import com.EduClicando.EduClicando.Models.Alternativa;
import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Controller.Aluno.AlunoRequestUsername;
import com.EduClicando.EduClicando.Models.Questao;
import com.EduClicando.EduClicando.Repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AlunoService {

    public final AlunoRepository alunoRepository;
    public final MascoteService mascoteService;

    public Aluno registroAluno(AlunoRequestCreate alunoNovo){
        var novoAluno = new Aluno();
        novoAluno.setDataNasc(alunoNovo.dataNasc());
        novoAluno.setName(alunoNovo.nome());
        novoAluno.setNomeDeUsuario(alunoNovo.nomeDeUsuario());
        novoAluno.setTelefone(alunoNovo.telefone());
        novoAluno.setEmail(alunoNovo.email());
        novoAluno.setSenha(alunoNovo.senha());
        novoAluno.setPontosTotais(0);
        novoAluno.setPontuacao(0);
        novoAluno.setNivel(1);
        mascoteService.registroMascote(novoAluno);
//       alunoRepository.save(novoAluno);
        return novoAluno;
    }

    public Aluno findAluno(String id){
       Optional<Aluno> optAluno = alunoRepository.findById(id);
       Aluno aluno = optAluno.orElse(null);
       return aluno;
    }

    public Aluno updateAluno(AlunoRequestUsername aluno, String id){
        var alunoBanco = findAluno(id);
        alunoBanco.setNomeDeUsuario(aluno.nomeDeUsuario());
        // alunoRepository.save(alunoBanco);
        return alunoBanco;
    }

    public void deleteAluno(String id){
        var alunoBanco = findAluno(id);
        alunoRepository.delete(alunoBanco);
    }
// Em standby por enquanto
//    public Aluno pontuarAlunoPorLicao(List<Questao> questoesAcertadas, String id){
//         var alunoAchado = findAluno(id);
//         var corretasPontos = 0;
//        List<Alternativa> alternativas = new ArrayList<>();
//        for (Questao questoesAcertada : questoesAcertadas) {
//            List<Alternativa> pAlternativas = questoesAcertada.getAlternativas();
//            alternativas.add(pAlternativas);
//        }
//        List<Boolean> corretas =  alternativas.stream().map(p -> p.getCorreta());
//        for (Boolean correta : corretas) {
//            if (correta) {
//              corretasPontos += 100;
//            }
//        }
//        var pontosALuno = alunoAchado.getPontuacao();
//        alunoAchado.setPontuacao(pontosALuno += corretasPontos);
//        return alunoAchado;
//    }
}
