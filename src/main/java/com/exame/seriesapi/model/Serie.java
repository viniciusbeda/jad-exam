package com.exame.seriesapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "series")
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da série é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "O gênero é obrigatório")
    @Column(nullable = false)
    private String genero;

    @NotNull(message = "O ano de lançamento é obrigatório")
    @Min(value = 1900, message = "Ano de lançamento inválido")
    @Column(nullable = false)
    private Integer anoLancamento;

    @NotNull(message = "A quantidade de temporadas é obrigatória")
    @Positive(message = "A quantidade de temporadas deve ser positiva")
    @Column(nullable = false)
    private Integer quantidadeTemporadas;

    @NotBlank(message = "A classificação indicativa é obrigatória")
    @Pattern(
            regexp = "Livre|12\\+|16\\+|18\\+",
            message = "Classificação deve ser: Livre, 12+, 16+ ou 18+"
    )
    @Column(nullable = false)
    private String classificacaoIndicativa;

    public Serie() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Integer getQuantidadeTemporadas() {
        return quantidadeTemporadas;
    }

    public void setQuantidadeTemporadas(Integer quantidadeTemporadas) {
        this.quantidadeTemporadas = quantidadeTemporadas;
    }

    public String getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(String classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }
}
