package com.EduClicando.EduClicando.Controller.Aluno;

import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Service.AlunoService;
import com.EduClicando.EduClicando.Service.MascoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;
    private final MascoteService mascoteService;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno registrarAluno(@RequestBody@Valid AlunoRequestCreate novoAluno){
        mascoteService.registroMascote(alunoService.registroAluno(novoAluno));
        return alunoService.registroAluno(novoAluno);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Aluno buscarAluno(@PathVariable String id){
       return alunoService.findAluno(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Aluno atualizarAluno(@RequestBody@Valid AlunoRequestUsername nomeUsuario,@PathVariable String id){
        return alunoService.updateAluno(nomeUsuario, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void apagarAluno (@PathVariable String id){
        alunoService.deleteAluno(id);
    }
}
