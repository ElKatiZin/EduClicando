package com.EduClicando.EduClicando.Controller.Aluno;

import com.EduClicando.EduClicando.Service.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/educlicando/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping("/Registro")
    public void registrarAluno(){

    }
}
