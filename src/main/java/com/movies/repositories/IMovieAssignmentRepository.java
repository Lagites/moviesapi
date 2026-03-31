package com.movies.repositories;

import com.movies.entities.MovieAssignment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IMovieAssignmentRepository extends JpaRepository<MovieAssignment, Integer> {
}
