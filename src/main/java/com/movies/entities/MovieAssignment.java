package com.movies.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@Entity
public class MovieAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY)
    private Person person;

    //1 = Actor, 2 = Director
    private int assignmentId;

    public MovieAssignment(){
    }

    public MovieAssignment(int id, Movie movie, Person person, int assignmentId) {
        this.id = id;
        this.movie = movie;
        this.person = person;
        this.assignmentId = assignmentId;
    }
}
