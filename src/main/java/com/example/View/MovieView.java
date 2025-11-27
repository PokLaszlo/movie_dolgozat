package com.example.View;

import java.util.List;

import com.example.Model.Movie;

public class MovieView {
    public void showMovies(List<Movie> movies) {
        System.out.printf("|%2s|%15s|%25s|%15s|\n", "id", "Cím", "Rendező", "Év");
        for (Movie movie : movies) {
            System.out.printf("\n|%2s|%15s|%25s|%15s|", 
                movie.getId(), 
                movie.getTitle(), 
                movie.getDirector(),
                movie.getReleaseYear()
            );
        }
    }

}
