package weg.senai.gerenciamentoCurso.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import weg.senai.gerenciamentoCurso.dto.curso.CursoRequest;
import weg.senai.gerenciamentoCurso.dto.curso.CursoResponse;
import weg.senai.gerenciamentoCurso.model.Curso;
import weg.senai.gerenciamentoCurso.service.CursoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/curso")
public class CursoController {

    private final CursoService cursoService;


    @PostMapping("/register")
    public ResponseEntity<CursoResponse> create(@RequestBody CursoRequest cursoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.create(cursoRequest));

    }

    @GetMapping("/list")
    public ResponseEntity<List<CursoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.listAll());

    }


    @GetMapping("/list/{id}")
    public ResponseEntity<CursoResponse> listId(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.findById(id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CursoResponse> update(@PathVariable("id") long id, @RequestBody CursoRequest cursoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.update(id, cursoRequest));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        cursoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
