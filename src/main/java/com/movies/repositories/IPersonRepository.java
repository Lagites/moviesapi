package com.movies.repositories;

import com.movies.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IPersonRepository extends JpaRepository<Person, Integer> {
    Optional<Person> findByFirstNameAndLastName(String firstName, String lastName);
}
