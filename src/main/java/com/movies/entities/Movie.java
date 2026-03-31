package com.movies.entities;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private int year;

    private int ageLimit;

    private int rating;

    private String synopsis;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MovieGenre> genres;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MovieAssignment> movieAssignments;

    public Movie(){
    }

    public Movie(int id, String name, int year, int ageLimit, int rating, String synopsis, List<MovieGenre> genres, List<MovieAssignment> movieAssignments) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.ageLimit = ageLimit;
        this.rating = rating;
        this.synopsis = synopsis;
        this.genres = genres;
        this.movieAssignments = movieAssignments;
    }
}
