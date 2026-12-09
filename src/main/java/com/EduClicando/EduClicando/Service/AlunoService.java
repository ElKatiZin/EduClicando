package com.EduClicando.EduClicando.Service;

import com.EduClicando.EduClicando.Controller.Aluno.AlunoRequestCreate;
import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlunoService {

    public final AlunoRepository alunoRepository;

    public Aluno registroAluno(AlunoRequestCreate alunoNovo){
        var novoAluno = new Aluno();
        novoAluno.setDataNasc(alunoNovo.dataNasc());
        novoAluno.setName(alunoNovo.nome());
        novoAluno.setNomeDeUsuario(alunoNovo.nomeDeUsuario());
        novoAluno.setTelefone(alunoNovo.telefone());
        novoAluno.setEmail(alunoNovo.email());
        novoAluno.setSenha(alunoNovo.senha());
//        alunoRepository.save(novoAluno);
        return novoAluno;
    }
}
