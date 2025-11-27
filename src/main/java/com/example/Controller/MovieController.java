package com.example.Controller;

import java.util.List;

import com.example.Model.Movie;
import com.example.Model.MovieSource;
import com.example.Model.Sqlite;
import com.example.View.MovieView;

public class MovieController {
    MovieSource movieSource = new MovieSource(new Sqlite());
    public void start() {
        List<Movie> movies = movieSource.get();
        MovieView movieView = new MovieView();
        movieView.showMovies(movies);
    }
}
