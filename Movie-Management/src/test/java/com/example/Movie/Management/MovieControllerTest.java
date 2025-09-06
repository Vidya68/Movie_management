package com.example.Movie.Management;

import com.example.Movie.Management.model.Movie;
import com.example.Movie.Management.repository.MovieRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MovieRepository repo;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createAndGetMovie() throws Exception {
        Movie m = new Movie();
        m.setTitle("Inception");
        m.setDirector("Christopher Nolan");
        m.setReleaseYear(2010);
        m.setRating(8.8);

        mockMvc.perform(post("/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(m)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Inception"));

        Long id = repo.findAll().get(0).getId();

        mockMvc.perform(get("/movies/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.director").value("Christopher Nolan"));
    }
}
