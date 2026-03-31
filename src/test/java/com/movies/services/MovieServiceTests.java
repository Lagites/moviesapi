package com.movies.services;

import com.movies.dtos.MovieDto;
import com.movies.entities.*;
import com.movies.repositories.IMovieRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("MovieService")
public class MovieServiceTests {
    @Mock
    private IMovieRepository movieRepository;

    @InjectMocks
    private MovieService movieService;

    private Movie movie;

    @BeforeEach
    void setUp() {
        movie = Movie.builder()
                .id(1)
                .name("mov1")
                .year(1999)
                .synopsis("test")
                .rating(1)
                .ageLimit(1)
                .build();
        var movieGenre = MovieGenre.builder().id(1).movie(movie)
                .genre(Genre.builder().id(1).name("action").build()).build();
        var assignment = MovieAssignment.builder().id(1).movie(movie)
                .person(Person.builder().firstName("foo").lastName("foo").build()).build();
        movie.setGenres(List.of(movieGenre));
        movie.setMovieAssignments(List.of(assignment));
    }

    @Test
    @DisplayName("findAll")
    void findAll_returnsList() {
        when(movieRepository.findAll()).thenReturn(List.of(movie));

        List<Movie> result = movieRepository.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getId()).isEqualTo(1);
        assertThat(result.getFirst().getName()).isEqualTo("mov1");
        assertThat(result.getFirst().getYear()).isEqualTo(1999);
    }

    @Test
    @DisplayName("getMovies")
    void getMovies_returnsDto() {
        when(movieRepository.findAll()).thenReturn(List.of(movie));

        List<MovieDto> result = movieService.getMovies();
        assertThat(result).hasSize(1);
    }
}
