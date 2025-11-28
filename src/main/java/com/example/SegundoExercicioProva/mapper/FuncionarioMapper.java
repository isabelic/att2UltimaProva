package com.example.SegundoExercicioProva.mapper;

import com.example.SegundoExercicioProva.dto.EnderecoRespostaDto;
import com.example.SegundoExercicioProva.dto.FuncionarioRequisicaoDto;
import com.example.SegundoExercicioProva.dto.FuncionarioRespostaDto;
import com.example.SegundoExercicioProva.model.Funcionario;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequisicaoDto funcionarioRequisicaoDto){
        return  new Funcionario(funcionarioRequisicaoDto.nome());
    }

    public FuncionarioRespostaDto toReponse(Funcionario funcionario){
        EnderecoRespostaDto enderecoRespostaDto = new EnderecoRespostaDto(
                funcionario.getEndereco().getRua(),
                funcionario.getEndereco().getNumero()
        );
        return new FuncionarioRespostaDto(funcionario.getNome(), enderecoRespostaDto);
    }
}
