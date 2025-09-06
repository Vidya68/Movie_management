package com.example.Movie.Management.repository;



import com.example.Movie.Management.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByTitleContainingIgnoreCaseOrDirectorContainingIgnoreCase(String title, String director);
}
