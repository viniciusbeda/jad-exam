package com.exame.seriesapi.controller;

import com.exame.seriesapi.model.Serie;
import com.exame.seriesapi.repository.SerieRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/series")
public class SerieController {

    private final SerieRepository serieRepository;

    public SerieController(SerieRepository serieRepository) {
        this.serieRepository = serieRepository;
    }

    // 1. Listar todas as séries (com paginação)
    @GetMapping
    public Page<Serie> listar(Pageable pageable) {
        return serieRepository.findAll(pageable);
    }

    // 2. Consultar uma série específica por ID
    @GetMapping("/{id}")
    public Serie buscarPorId(@PathVariable Long id) {
        return serieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Série não encontrada"
                ));
    }

    // 3. Adicionar uma nova série
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Serie criar(@RequestBody @Valid Serie serie) {
        return serieRepository.save(serie);
    }

    // 4. Atualizar série existente
    @PutMapping("/{id}")
    public Serie atualizar(@PathVariable Long id,
                           @RequestBody @Valid Serie dadosAtualizados) {

        Serie existente = serieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Série não encontrada"
                ));

        existente.setNome(dadosAtualizados.getNome());
        existente.setGenero(dadosAtualizados.getGenero());
        existente.setAnoLancamento(dadosAtualizados.getAnoLancamento());
        existente.setQuantidadeTemporadas(dadosAtualizados.getQuantidadeTemporadas());
        existente.setClassificacaoIndicativa(dadosAtualizados.getClassificacaoIndicativa());

        return serieRepository.save(existente);
    }

    // 5. Remover série
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        Serie existente = serieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Série não encontrada"
                ));

        serieRepository.delete(existente);
    }
}
