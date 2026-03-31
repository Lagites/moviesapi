package com.movies.services;

import com.movies.dtos.MovieDto;
import com.movies.entities.*;
import com.movies.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class MovieService {

    @Autowired
    private IMovieRepository movieRepository;

    @Autowired
    private IPersonRepository personRepository;

    @Autowired
    private IMovieAssignmentRepository movieAssignmentRepository;

    @Autowired
    private IGenreRepository genreRepository;

    @Autowired
    private IMovieGenreRepository movieGenreRepository;

    public List<MovieDto> getMovies(){
        return movieRepository.findAll().stream().map(MovieDto::toDto).toList();
    }

    public List<MovieDto> searchMovies(String name, Integer year){
        return movieRepository.search(name,year).stream().map(MovieDto::toDto).toList();
    }

    //TODO:Update
    /*
    @Transactional
    public void update(MovieDto dto){
        Optional<Movie> movie = movieRepository.findByName(dto.getName());
        if(movie.isPresent()){

        }
    }
     */

    @Transactional
    public void insertAll(List<MovieDto> dto){
        dto.forEach(this::insert);
    }

    //Parses Dto object and data into correct database tables.
    @Transactional
    public void insert(MovieDto dto){
        if(movieRepository.findByName(dto.name).isEmpty()){
            //Add movie information
            var movie = Movie.builder().name(dto.name).year(dto.year).synopsis(dto.synopsis).rating(dto.ageLimit).ageLimit(dto.ageLimit)
                    //.movieAssignments(Stream.concat(assignments,Stream.of(director)).toList())
                    .build();
            var finalMovie = movieRepository.save(movie);
            //Add actors
            var assignments = dto.actors.stream().map(actor -> MovieAssignment.builder()
                    .movie(finalMovie)
                    .assignmentId(1)
                    .person(addPerson(actor.firstName, actor.lastName))
                    .build());
            //Add director
            var director = MovieAssignment.builder()
                    .movie(finalMovie)
                    .assignmentId(2)
                    .person(addPerson(dto.director.firstName, dto.director.lastName))
                    .build();
            //Add genres
            var genres = dto.genres.stream().map(genre -> MovieGenre.builder()
                    .movie(finalMovie)
                    .genre(addGenre(genre))
                    .build()
            );
            movieAssignmentRepository.saveAll(Stream.concat(assignments,Stream.of(director)).toList());
            movieGenreRepository.saveAll(genres.toList());
        }
    }

    // Checks if the person is found in database. Add person if not found
    private Person addPerson(String firstName, String lastName){
        var person = personRepository.findByFirstNameAndLastName(firstName,lastName);
        if(person.isPresent())
            return person.get();
        else{
            var newPerson = Person.builder().firstName(firstName).lastName(lastName).build();
            personRepository.save(newPerson);
            return newPerson;
        }
    }

    // Checks if the genre is found in database. Add genre if not found
    private Genre addGenre(String name){
        var genre = genreRepository.findByName(name);
        if(genre.isPresent())
            return genre.get();
        else{
            var newGenre = Genre.builder().name(name).build();
            genreRepository.save(newGenre);
            return newGenre;
        }
    }
}
