package com.EduClicando.EduClicando.Controller.Aluno;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AlunoRequestCreate(@Size(min = 11, max = 11)
                                 String telefone,
                                 @NotEmpty
                                 String nome,
                                 @NotEmpty
                                 String nomeDeUsuario,
                                 @Email
                                 String email,
                                 @NotEmpty
                                 String senha,
                                 @NotNull
                                 LocalDate dataNasc) {
}
