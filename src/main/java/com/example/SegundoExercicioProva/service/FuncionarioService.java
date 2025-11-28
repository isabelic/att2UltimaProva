package com.example.SegundoExercicioProva.service;

import com.example.SegundoExercicioProva.exception.FuncionarioNaoExisteException;
import com.example.SegundoExercicioProva.dto.FuncionarioRequisicaoDto;
import com.example.SegundoExercicioProva.dto.FuncionarioRespostaDto;
import com.example.SegundoExercicioProva.mapper.EnderecoMapper;
import com.example.SegundoExercicioProva.mapper.FuncionarioMapper;
import com.example.SegundoExercicioProva.model.Endereco;
import com.example.SegundoExercicioProva.model.Funcionario;
import com.example.SegundoExercicioProva.repository.EnderecoRepository;
import com.example.SegundoExercicioProva.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final EnderecoRepository enderecoRepository;
    private final FuncionarioMapper funcionarioMapper;
    private final EnderecoMapper enderecoMapper;



    public FuncionarioRespostaDto criarFuncionario(FuncionarioRequisicaoDto funcionarioRequisicaoDto){
        Endereco endereco = enderecoMapper.toEntity(funcionarioRequisicaoDto.enderecoRequisicaoDto());
        Funcionario funcionario = funcionarioMapper.toEntity(funcionarioRequisicaoDto);
        endereco.setFuncionario(funcionario);
        funcionario.setEndereco(endereco);
        enderecoRepository.save(endereco);
        funcionarioRepository.save(funcionario);

        return funcionarioMapper.toReponse(funcionario);
    }

    public FuncionarioRespostaDto buscarFuncionarioPorId(Long id){
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new FuncionarioNaoExisteException());
        return funcionarioMapper.toReponse(funcionario);
    }
}
