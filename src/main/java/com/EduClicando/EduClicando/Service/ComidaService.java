package com.EduClicando.EduClicando.Service;

import com.EduClicando.EduClicando.Controller.Comida.ComidaRequest;
import com.EduClicando.EduClicando.Controller.Comida.ComidaResponse;
import com.EduClicando.EduClicando.Models.Aluno;
import com.EduClicando.EduClicando.Models.Comida;
import com.EduClicando.EduClicando.Repository.ComidaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComidaService {

    // cadastrar uma comida nova V
    // checar se comida já existe
    // comida sacia V
    // comida preço V
    public final ComidaRepository comidaRepository;

    public void AdicionarComida (ComidaRequest comida) {
        if (comida.comidaNome().isEmpty()||comida.comidaNome().isBlank()) {
            throw new RuntimeException("O nome está vazio, insira um nome válido.");
        } else if (comida.comidaValor().equals(0)||comida.comidaValor().describeConstable().isEmpty()) {
            throw new RuntimeException("O valor não pode ser zero");
        } else if (comida.fomeSaciada() <= 0) {
            throw new RuntimeException("A saciação não pode ser zero");
        } else if (comida.imgLink().isBlank()) {
            throw new RuntimeException("Insira uma imagem ao menos");
        }
        var comidanova = new Comida();
        comidanova.setComidaNome(comida.comidaNome());
        comidanova.setComidaValor(comida.comidaValor());
        comidanova.setFomeSaciada(comida.fomeSaciada());
        comidanova.setImgLink(comida.imgLink());
        comidaRepository.save(comidanova);
    }

    public Comida AlterarComida (ComidaRequest comida, String id) {
        var comidanova = findComida(id);
        comidanova.setComidaNome(comida.comidaNome());
        comidanova.setComidaValor(comida.comidaValor());
        comidanova.setFomeSaciada(comida.fomeSaciada());
        comidanova.setImgLink(comida.imgLink());

        return comidanova;
    }
    public Comida findComida(String id) {
        Optional<Comida> optComida = comidaRepository.findById(id);
        Comida comida = optComida.orElse(null);
        return comida;
    }

    public void apagarComida(String id){
        comidaRepository.delete(comidaRepository.getReferenceById(id));
    }
}
