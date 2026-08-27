package com.cadastrogames.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do jogo é obrigatório")
    private String nome;

    @NotBlank(message = "A plataforma é obrigatória")
    private String plataforma;

    @NotBlank(message = "O gênero é obrigatório")
    private String genero;

    @NotNull(message = "O ano de lançamento é obrigatório")
    private Integer anoLancamento;

    @NotBlank(message = "A produtora é obrigatória")
    private String produtora;

    @Min(value = 0, message = "A nota mínima é 0")
    @Max(value = 10, message = "A nota máxima é 10")
    private Double nota;

    @NotBlank(message = "O status é obrigatório")
    private String status;

    private String imagemUrl;

    public Jogo() {}

    // Construtor completo ajustado com imagemUrl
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

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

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
}