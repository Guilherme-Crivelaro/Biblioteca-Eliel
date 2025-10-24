package com.example.bibliotecaDigital.repository;

import com.example.bibliotecaDigital.model.Livros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livros, Long> {
}
