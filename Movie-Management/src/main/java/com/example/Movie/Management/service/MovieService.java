package com.example.Movie.Management.service;

import com.example.Movie.Management.model.Movie;
import com.example.Movie.Management.repository.MovieRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository repo;

    public MovieService(MovieRepository repo) {
        this.repo = repo;
    }

    public List<Movie> list(String q) {
        if (q == null || q.isBlank()) {
            return repo.findAll();
        }
        return repo.findByTitleContainingIgnoreCaseOrDirectorContainingIgnoreCase(q, q);
    }

    public Optional<Movie> get(Long id) {
        return repo.findById(id);
    }

    public Movie create(Movie movie) {
        return repo.save(movie);
    }

    public Movie update(Long id, Movie movieData) {
        return repo.findById(id)
                .map(m -> {
                    m.setTitle(movieData.getTitle());
                    m.setDirector(movieData.getDirector());
                    m.setReleaseYear(movieData.getReleaseYear());
                    m.setRating(movieData.getRating());
                    return repo.save(m);
                }).orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
