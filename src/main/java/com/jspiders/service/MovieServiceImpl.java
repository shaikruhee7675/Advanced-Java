package com.jspiders.service;

import com.jspiders.dao.MovieDao;
import com.jspiders.dao.MovieDaoImpl;
import com.jspiders.dto.MovieDto;
import com.jspiders.entity.MovieEntity;

import java.util.List;

public class MovieServiceImpl  implements MovieService{

    private MovieDao movieDao;

    public void  addMovie(MovieDto movieDto){

        //Convert movieDto to MovieEntity

        MovieEntity movieEntity = new MovieEntity();

        //mapping movieDto to movieEntity
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setDuration(movieDto.getDuration());
        movieEntity.setCertification(movieDto.getCertification());
        movieEntity.setLanguage(movieDto.getLanguage());
        movieEntity.setStatus(MovieDto.getStatus());
        movieEntity.setCreatedBy(movieDto.getCreatedBy());

        movieDao.addMovie(movieEntity);
    }

    @Override
    public MovieEntity getMovie(Long movieId) {
        return null;
    }

    @Override
    public List<MovieEntity> getAllMovies() {
        return List.of();
    }


}
