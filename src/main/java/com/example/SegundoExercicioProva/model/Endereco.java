package com.example.SegundoExercicioProva.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "endereco")
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String rua;

    private String numero;

    @OneToOne
    @JoinColumn(name = "funcionario_ID", unique = true)
    private Funcionario funcionario;


    public Endereco(String rua, String numero){
    this.rua = rua;
    this.numero = numero;
}
}
