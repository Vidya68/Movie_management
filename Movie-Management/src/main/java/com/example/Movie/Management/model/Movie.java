package com.example.Movie.Management.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String director;

    @Min(1888)
    @Max(2100)
    @Column(name = "release_year")
    private int releaseYear;

    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double rating;

    // getters and setters
}

