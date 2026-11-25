package com.EduClicando.EduClicando.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Entity @Table(name = "Questao")


public class Questao {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    @Column(name = "questao_id")
    private Long id;
    @Column(length = 16384, nullable = false)
    private String enunciado;
    @Column(length = 2048)
    private String linkImagem;
    @OneToMany(mappedBy = "questao")
    private List<Alternativa> alternativas;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "licao_id")
    private Licao licao;

    @OneToMany(mappedBy = "questao")
    private List<Alternativa> alternativaList;


}
