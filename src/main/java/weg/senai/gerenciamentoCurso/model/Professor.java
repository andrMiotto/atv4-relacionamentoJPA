package weg.senai.gerenciamentoCurso.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "professor")
public class Professor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private int idade;

    @Column(nullable = false)
    private String especializacao;

    @OneToMany(mappedBy = "professor")
    private List<Curso> cursos;


    public Professor(String nome, int idade, String especializacao) {
        this.nome = nome;
        this.idade = idade;
        this.especializacao = especializacao;
    }
}
