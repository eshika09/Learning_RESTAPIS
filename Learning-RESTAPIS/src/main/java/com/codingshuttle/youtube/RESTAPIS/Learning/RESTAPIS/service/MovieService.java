package com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.service;

import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.entity.Movie;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
    public Movie createMovie(Movie m){
        return movieRepository.save(m);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Optional findById(Long id) {
        return movieRepository.findById(id);
    }

    public Movie updateMovie(long id, Movie m) {
        Optional existingMovie=movieRepository.findById(id);
        if(existingMovie.isPresent()){
            Movie updatedMovie= (Movie) existingMovie.get();
            updatedMovie.setDirector(m.getDirector());
            updatedMovie.setGenre(m.getGenre());
            updatedMovie.setTitle(m.getTitle());
            updatedMovie.setRating(m.getRating());
            return movieRepository.save(updatedMovie);
        }return null;
    }

    public String deletebyid(long id) {
        Optional<Movie> existingMovie=movieRepository.findById(id);
        if(existingMovie.isPresent()){
            movieRepository.deleteById(id);
            return "Movie with id:"+id+" is deleted";
        }return "Movie doesn't exist";
    }
}
