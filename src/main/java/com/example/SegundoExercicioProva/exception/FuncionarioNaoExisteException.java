package com.example.SegundoExercicioProva.exception;

public class FuncionarioNaoExisteException extends RuntimeException{
    public FuncionarioNaoExisteException(){
        super("Funcionário não encontrado!");
    }
}
