package com.example.SegundoExercicioProva.mapper;

import com.example.SegundoExercicioProva.dto.EnderecoRequisicaoDto;
import com.example.SegundoExercicioProva.model.Endereco;
import org.springframework.stereotype.Component;

@Component
public class EnderecoMapper {
    public Endereco toEntity(EnderecoRequisicaoDto enderecoRequisicaoDto){
        return new Endereco(enderecoRequisicaoDto.rua(), enderecoRequisicaoDto.numero());
    }


}
