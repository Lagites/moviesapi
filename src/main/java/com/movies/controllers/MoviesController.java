package com.movies.controllers;

import com.movies.dtos.MovieDto;
import com.movies.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
@CrossOrigin
public class MoviesController {

    @Autowired
    MovieService movieService;

    @GetMapping("/movies")
    List<MovieDto> all() {
        return movieService.getMovies();
    }

    @GetMapping("/search")
    List<MovieDto> search(@RequestParam(required = false) String name, @RequestParam(required = false) Integer year) {
        return movieService.searchMovies(name, year);
    }

    /*TODO: Update
    @PutMapping("/movie")
    ResponseEntity<?> update(@RequestBody MovieDto movie) {
        movieService.update(movie);
        return new ResponseEntity<>(movie, HttpStatus.OK);
    }
     */

    @PostMapping("/movie")
    ResponseEntity<?> insert(@RequestBody MovieDto movie) {
        movieService.insert(movie);
        return new ResponseEntity<>(movie, HttpStatus.OK);
    }

    @PostMapping("/movies")
    ResponseEntity<?> importJson(@RequestBody List<MovieDto> movies ) {
        movieService.insertAll(movies);
        return new ResponseEntity<>("ok", HttpStatus.OK);
    }

}
