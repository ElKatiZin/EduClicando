package com.EduClicando.EduClicando.Controller.Aluno;


import java.time.LocalDate;
public record AlunoResponse(String telefone,
                            String nome,
                            String nomeDeUsuario,
                            LocalDate dataNasc) {
}
