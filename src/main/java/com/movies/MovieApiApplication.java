package com.movies;

import com.movies.services.MovieService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@Configuration
@ComponentScan({"com.movies.controllers", "com.movies.services","com.movies.config"})
@EntityScan(basePackages = {"com.movies.entities"})
@EnableJpaRepositories(basePackages = {"com.movies.repositories"})
public class MovieApiApplication {
	@Bean
	public MovieService getMovieService() { return new MovieService(); }
	public static void main(String[] args) {
		SpringApplication.run(MovieApiApplication.class, args);
	}

}
