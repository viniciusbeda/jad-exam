package com.exame.seriesapi.repository;

import com.exame.seriesapi.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SerieRepository extends JpaRepository<Serie, Long> {
}
