package com.EduClicando.EduClicando.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity

@Table(name = "Mascote")

public class Mascote {

    @Id
    @Column(name = "id_usuario")
    private String telefoneDoUsuario;

    @JoinColumn(name = "id_usuario")
    @OneToOne(cascade = CascadeType.ALL)
    private Aluno aluno;

    @Column (name = "Nome_Mascote")
    private String nome;
    private Integer fome;
    private Integer tedio;
    private Double matematica;
    private Double portugues;
    private Double tecnologia;
    private Integer mNivel;
    private Integer pNivel;
    private Integer cNivel;



}
