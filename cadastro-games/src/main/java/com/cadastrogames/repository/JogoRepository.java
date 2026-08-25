package com.cadastrogames.repository;

import com.cadastrogames.entity.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JogoRepository extends JpaRepository<Jogo, Long> {
    
    // Pesquisar por nome (ignorando maiúsculas/minúsculas)
    List<Jogo> findByNomeContainingIgnoreCase(String nome);
    
    // Filtrar por plataforma
    List<Jogo> findByPlataformaContainingIgnoreCase(String plataforma);
}


