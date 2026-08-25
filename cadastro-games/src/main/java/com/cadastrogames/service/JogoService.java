package com.cadastrogames.service;

import com.cadastrogames.entity.Jogo;
import com.cadastrogames.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public List<Jogo> listarTodos() {
        return repository.findAll();
    }

    public Jogo salvar(Jogo jogo) {
        return repository.save(jogo);
    }

    public Optional<Jogo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public List<Jogo> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Jogo> filtrarPorPlataforma(String plataforma) {
        return repository.findByPlataformaContainingIgnoreCase(plataforma);
    }
}