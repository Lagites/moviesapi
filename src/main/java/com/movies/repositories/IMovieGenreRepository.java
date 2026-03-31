package com.movies.repositories;

import com.movies.entities.MovieGenre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMovieGenreRepository extends JpaRepository<MovieGenre, Integer> {
}
