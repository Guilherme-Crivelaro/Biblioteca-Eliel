package com.example.bibliotecaDigital.service;

import com.example.bibliotecaDigital.model.Livros;
import com.example.bibliotecaDigital.repository.LivroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class LivroService {
    @Autowired
    private LivroRepository jpaLivroRepository;

    public List<Livros> findAll() {
        return jpaLivroRepository.findAll();
    }

    public Optional<Livros> findById(Long uuid) {
        return jpaLivroRepository.findById(uuid);
    }

    @Transactional
    public Livros save(Livros livro) {
        return jpaLivroRepository.save(livro);
    }

    @Transactional
    public Livros update(Long uuid, Livros livro) {
        jpaLivroRepository.findById(uuid);

        livro.setTitulo(livro.getTitulo());
        livro.setAutor(livro.getAutor());
        livro.setCategoria(livro.getCategoria());
        livro.setQtdPaginas(livro.getQtdPaginas());

        jpaLivroRepository.save(livro);

        return livro;
    }

    @Transactional
    public void delete(Livros livro) {
        jpaLivroRepository.delete(livro);
    }
}
