package com.movies.repositories;

import com.movies.entities.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IMovieRepository extends JpaRepository<Movie, Integer> {
    Optional<Movie> findByName(String name);

    /**
     * search: matches name (case-insensitive, partial) and optionally
     * filters by year. Passing {@code null} for either param skips
     * that filter, so the same query serves all combinations.
     */
    @Query("""
            SELECT m FROM Movie m
            WHERE (:name IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%')))
              AND (:year IS NULL OR m.year = :year)
            ORDER BY m.name
            """)
    List<Movie> search(@Param("name") String name,
                       @Param("year") Integer year);
}
