package com.movies.dtos;

import com.movies.entities.MovieAssignment;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Optional;

@Getter
@Builder
public class PersonDto {
    
    public String firstName;
    
    public String lastName;

    public PersonDto(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static List<PersonDto> getActors(List<MovieAssignment> assignments){
        return assignments.stream().filter(a -> a.getAssignmentId() == 1)
                .map(a -> PersonDto.builder()
                        .firstName(a.getPerson().getFirstName())
                        .lastName(a.getPerson().getLastName())
                        .build()
                ).toList();
    }

    public static Optional<PersonDto> getDirector(List<MovieAssignment> assignments){
        return assignments.stream().filter(a -> a.getAssignmentId() == 2)
                .map(a -> PersonDto.builder()
                        .firstName(a.getPerson().getFirstName())
                        .lastName(a.getPerson().getLastName())
                        .build()
                ).findFirst();
    }
}
