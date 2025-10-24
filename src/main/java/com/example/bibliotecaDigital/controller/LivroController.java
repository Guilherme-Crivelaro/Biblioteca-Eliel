package com.example.bibliotecaDigital.controller;

import com.example.bibliotecaDigital.model.Livros;
import com.example.bibliotecaDigital.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livro")

public class LivroController {
    @Autowired
    private LivroService service;

    @PostMapping
    public ResponseEntity<Livros> save(@RequestBody Livros livro) {
        return ResponseEntity.ok(service.save(livro));
    }

    @GetMapping
    public ResponseEntity<List<Livros>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }
    @DeleteMapping
    public void delet(@RequestBody Livros livro) {
        service.delete(livro);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Livros>> findById(@PathVariable Long uuid) {
        return ResponseEntity.ok(service.findById(uuid));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livros> update(@PathVariable Long id, @RequestBody Livros livro) {
        return ResponseEntity.ok(service.update(id, livro));
    }


}
