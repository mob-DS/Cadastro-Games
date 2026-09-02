package com.cadastrogames.entity;

// Importações das anotações do Jakarta Persistence (JPA / Hibernate)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Importações das anotações do Jakarta Validation (Bean Validation)
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Entidade de domínio que representa a tabela 'jogo' no Banco de Dados.
 * Utiliza anotações do Jakarta Persistence (JPA) para ORM (Mapeamento Objeto-Relacional)
 * e Bean Validation para regras de validação dos dados no Back-End.
 */
@Entity
public class Jogo {

    /**
     * Chave Primária (Primary Key) da tabela.
     * @GeneratedValue com estratégia IDENTITY delega o auto-incremento ao banco (Ex: AUTO_INCREMENT no MySQL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Validação: @NotBlank impede que o campo seja nulo ou apenas espaços em branco.
     */
    @NotBlank(message = "O nome do jogo é obrigatório")
    private String nome;

    @NotBlank(message = "A plataforma é obrigatória")
    private String plataforma;

    @NotBlank(message = "O gênero é obrigatório")
    private String genero;

    /**
     * Validação: @NotNull é utilizado para Tipos Primitivos de Envoltório (Wrapper Classes) como Integer/Double.
     */
    @NotNull(message = "O ano de lançamento é obrigatório")
    private Integer anoLancamento;

    @NotBlank(message = "A produtora é obrigatória")
    private String produtora;

    /**
     * Regras de intervalo para a nota de avaliação do jogo (escala de 0.0 a 10.0).
     */
    @Min(value = 0, message = "A nota mínima é 0")
    @Max(value = 10, message = "A nota máxima é 10")
    private Double nota;

    @NotBlank(message = "O status é obrigatório")
    private String status;

    /**
     * Guarda o link/URL da imagem recuperada da API externa da RAWG.
     */
    private String imagemUrl;

    /**
     * Construtor Padrão (Sem argumentos).
     * Obrigatório para que o Hibernate/JPA consiga instanciar o objeto via Reflection ao consultar o Banco.
     */
    public Jogo() {}

    /**
     * Construtor Completo com parâmetros.
     * Útil para criação manual de instâncias, testes unitários ou cargas de dados iniciais.
     */
    public Jogo(Long id, String nome, String plataforma, String genero, Integer anoLancamento, String produtora, Double nota, String status, String imagemUrl) {
        this.id = id;
        this.nome = nome;
        this.plataforma = plataforma;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.produtora = produtora;
        this.nota = nota;
        this.status = status;
        this.imagemUrl = imagemUrl;
    }

    // =========================================================================
    // Métodos Getters e Setters
    // Utilizados pelo Spring Boot, Thymeleaf e Jackson (JSON) para ler e alterar propriedades.
    // =========================================================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }

    public String getProdutora() { return produtora; }
    public void setProdutora(String produtora) { this.produtora = produtora; }

    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }
}