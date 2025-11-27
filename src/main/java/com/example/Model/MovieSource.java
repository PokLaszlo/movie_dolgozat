package com.example.Model;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MovieSource implements DataView<Movie> {

    Database db;
    List<Movie> movies = new ArrayList<>();

    public MovieSource(Database database) {
        this.db = database;
    }
    @Override
    public List<Movie> get() {
        try {
            return try_get();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return null;
        }   
    }
    @Override
    public void create(Movie data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public void update(Movie data, int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    private List<Movie> try_get() throws SQLException {
        Connection con = db.connect();
        String sql = "SELECT * FROM movies";
        Statement ps = con.createStatement();
        ResultSet rs = ps.executeQuery(sql);
        while (rs.next()) {
            Movie movie = new Movie();
            movie.setId(rs.getInt("id"));
            movie.setTitle(rs.getString("title"));
            movie.setDirector(rs.getString("director"));
            movie.setReleaseYear(rs.getInt("release_year"));
            movie.setGenre(rs.getString("genre"));
            movies.add(movie); 
        }
        return movies;
    }
    
}
