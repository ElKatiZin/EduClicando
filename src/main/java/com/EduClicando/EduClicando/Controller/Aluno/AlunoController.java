package com.EduClicando.EduClicando.Controller.Aluno;

import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno registrarAluno(@RequestBody@Valid AlunoRequestCreate novoAluno){
        return alunoService.registroAluno(novoAluno);
    }
}
