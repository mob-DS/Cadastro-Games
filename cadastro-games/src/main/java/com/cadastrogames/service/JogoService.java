package com.cadastrogames.service;

import com.cadastrogames.entity.Jogo;
import com.cadastrogames.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada de Serviço (Service Layer) responsável pela regra de negócio da aplicação.
 * A anotação @Service registra esta classe como um Bean gerenciado pelo Spring IoC/DI (Inversão de Controle e Injeção de Dependência).
 * Funciona como um intermediário entre a camada de controle (Controller) e a camada de acesso aos dados (Repository).
 */
@Service
public class JogoService {

    /**
     * Injeção de dependência via atributo 'final' para garantir a imutabilidade do repositório.
     */
    private final JogoRepository repository;

    /**
     * Injeção de Dependência via Construtor.
     * Boa prática recomendada pelo Spring Framework, dispensando o uso do @Autowired direto no atributo.
     * Facilita a criação de testes unitários com mocks.
     * 
     * @param repository Instância de JogoRepository injetada automaticamente pelo Spring.
     */
    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    /**
     * Recupera todos os jogos cadastrados no banco de dados.
     * 
     * @return Lista contendo todas as entidades Jogo encontradas.
     */
    public List<Jogo> listarTodos() {
        return repository.findAll();
    }

    /**
     * Persiste ou atualiza um jogo no banco de dados.
     * Caso o objeto 'jogo' possua ID nulo, o Hibernate executará um INSERT.
     * Caso o objeto já possua um ID existente, será executado um UPDATE.
     * 
     * @param jogo Entidade Jogo contendo as informações enviadas pelo formulário.
     * @return A entidade Jogo salva e atualizada com o ID gerado pelo banco.
     */
    public Jogo salvar(Jogo jogo) {
        return repository.save(jogo);
    }

    /**
     * Busca um jogo específico pela sua chave primária (ID).
     * Retorna um Wrapper 'Optional' para evitar erros de NullPointerException.
     * 
     * @param id Identificador único do jogo.
     * @return Um Optional contendo o Jogo se encontrado, ou vazio (Optional.empty()) caso contrário.
     */
    public Optional<Jogo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /**
     * Remove um registro do banco de dados com base no ID fornecido.
     * 
     * @param id Identificador único do jogo a ser excluído.
     */
    public void excluir(Long id) {
        repository.deleteById(id);
    }

    /**
     * Realiza uma busca textual pelo nome do jogo de forma insensível a maiúsculas/minúsculas.
     * Utiliza a convenção de Query Methods do Spring Data JPA.
     * 
     * @param nome Trecho ou nome completo do jogo pesquisado.
     * @return Lista de jogos que atendem ao critério de busca.
     */
    public List<Jogo> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    /**
     * Filtra os jogos com base na plataforma cadastrada.
     * 
     * @param plataforma Nome da plataforma (Ex: PC, PlayStation 5).
     * @return Lista de jogos associados à plataforma especificada.
     */
    public List<Jogo> filtrarPorPlataforma(String plataforma) {
        return repository.findByPlataformaContainingIgnoreCase(plataforma);
    }
}