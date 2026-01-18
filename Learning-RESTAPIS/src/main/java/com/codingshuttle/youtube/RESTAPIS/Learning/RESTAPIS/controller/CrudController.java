package com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.controller;

import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.entity.Movie;
import com.codingshuttle.youtube.RESTAPIS.Learning.RESTAPIS.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/CRUD")//used to generate endpoint for the entire class
public class CrudController {
    @Autowired
    private MovieService movieService;
    //CREATE
    @PostMapping("/movie")
    public Movie createMovie(@RequestBody Movie m){
    return movieService.createMovie(m);
    }
    //READ
    //all the movies
    @GetMapping("/allMovies")
    public List<Movie> getAllMovies(){
        return movieService.getAllMovies();
    }
    //movie by id
    @GetMapping("/movie/{id}")
    public Movie getMovie(@PathVariable Long id){
        if(movieService.findById(id).isPresent()){
            return (Movie) movieService.findById(id).get();
        }
        return null;
    }
    //UPDATE
    @PutMapping("/updateMovie/{id}")
    public Movie updateMovie(@PathVariable long id, @RequestBody Movie m){
        Movie updatedMovie=movieService.updateMovie(id, m);
        return updatedMovie;
    }
    //DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable long id){
        String response=movieService.deletebyid(id);
        return response;
    }
}
