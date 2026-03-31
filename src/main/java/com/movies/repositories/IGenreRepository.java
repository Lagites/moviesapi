package com.movies.repositories;

import com.movies.entities.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IGenreRepository extends JpaRepository<Genre, Integer> {
    Optional<Genre> findByName(String name);
}
