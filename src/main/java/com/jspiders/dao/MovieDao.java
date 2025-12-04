package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public interface MovieDao {
    void addMovie(MovieEntity movieEntity);
    void getMovie(long movieId);
    void updateMovie(long movieId);
    void deleteMovie(long movieId);

    List<MovieEntity> getMovieByStatus(MovieStatus status);

    MovieEntity getMovieByTitle(String title);

}
