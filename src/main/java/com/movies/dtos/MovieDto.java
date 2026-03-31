package com.movies.dtos;

import com.movies.entities.Movie;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MovieDto {

    public String name;

    public int year;

    public int ageLimit;

    public int rating;

    public String synopsis;

    public List<String> genres;

    public List<PersonDto> actors;

    public PersonDto director;

    public MovieDto(String name, int year, int ageLimit, int rating, String synopsis, List<String> genres, List<PersonDto> actors, PersonDto director) {
        this.name = name;
        this.year = year;
        this.ageLimit = ageLimit;
        this.rating = rating;
        this.synopsis = synopsis;
        this.genres = genres;
        this.actors = actors;
        this.director = director;
    }

    public static MovieDto toDto(Movie movie){
        return new MovieDto(movie.getName(),movie.getYear(),movie.getAgeLimit()
                ,movie.getRating(),movie.getSynopsis()
                ,movie.getGenres().stream().map(movieGenre -> movieGenre.getGenre().getName()).toList()
                ,PersonDto.getActors(movie.getMovieAssignments())
                ,PersonDto.getDirector(movie.getMovieAssignments()).orElse(null)
        );
    }
}

