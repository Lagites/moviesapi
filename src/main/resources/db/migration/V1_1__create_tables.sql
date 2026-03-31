CREATE TABLE movie
(
    id int IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    year int,
    age_limit int,
    rating int,
    synopsis VARCHAR(2000)
);

CREATE TABLE person
(
    id int IDENTITY(1,1) PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50)
);

CREATE TABLE genre
(
    id int IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50)
);

CREATE TABLE movie_assignment
(
    id int IDENTITY(1,1) PRIMARY KEY,
    movie_id int,
    person_id int,
    assignment_id int, -- 1 = actor, 2 = director
    CONSTRAINT fk_Movieassignment FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_Person FOREIGN KEY (person_id) REFERENCES person(id)
);

CREATE TABLE movie_genre
(
    id int IDENTITY(1,1) PRIMARY KEY,
    movie_id int,
    genre_id int,
    CONSTRAINT fk_Moviegenre FOREIGN KEY (movie_id) REFERENCES movie(id),
    CONSTRAINT fk_Genre FOREIGN KEY (genre_id) REFERENCES genre(id)
);

GO