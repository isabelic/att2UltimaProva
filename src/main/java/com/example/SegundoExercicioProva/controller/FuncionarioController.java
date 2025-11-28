package com.example.SegundoExercicioProva.controller;

import com.example.SegundoExercicioProva.dto.FuncionarioRequisicaoDto;
import com.example.SegundoExercicioProva.dto.FuncionarioRespostaDto;
import com.example.SegundoExercicioProva.service.FuncionarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/funcionarios")
@AllArgsConstructor
public class FuncionarioController {
    private final FuncionarioService funcionarioService;

    @PostMapping
    public ResponseEntity<FuncionarioRespostaDto> criarFuncionario(
            @RequestBody  FuncionarioRequisicaoDto funcionarioRequisicaoDto
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(funcionarioService.criarFuncionario(funcionarioRequisicaoDto));
    }

}
