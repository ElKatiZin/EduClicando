package com.EduClicando.EduClicando.Service;

import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Models.Mascote;
import com.EduClicando.EduClicando.Repository.MascoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MascoteService {

    private final MascoteRepository mascoteRepository;

    public void registroMascote(Aluno novoAluno){
        Mascote novoMascote1 = new Mascote(novoAluno.getTelefone(), novoAluno, "Sem nome", 0,100,0.0,0.0,0.0,0,0,1);
        // mascoteRepository.save(novoMascote1);
    }
}
