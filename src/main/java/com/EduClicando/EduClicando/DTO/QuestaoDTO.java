package com.EduClicando.EduClicando.DTO;

import com.EduClicando.EduClicando.Models.Licao;

import java.util.List;

public record QuestaoDTO(Long id, String enuciado, String linkImagem, List alternativas, Licao licao, List alternativaList)
{}
