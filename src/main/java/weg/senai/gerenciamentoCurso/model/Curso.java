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
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String area;

    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;

    public Curso(String nome, String area) {
        this.nome = nome;
        this.area = area;
    }
}
