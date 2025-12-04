package com.jspiders.dao;

import config.DBConfig;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class MovieDaoImpl {

    public void addMovie(MovieEntity movieEntity){
        System.out.println("Adding movie");
        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        session.persist(movieEntity);
        transaction.commit();
        session.close();
    }


    public MovieEntity getMovie(long movieId){
        System.out.println("Getting movie by Id"+movieId);
        Session session= DBConfig.getSession();
        session.close();
        return null;
    }
    public  void updateMovie(long movieId){
        System.out.println("Updating movie by Id"+movieId);
        Session session= DBConfig.getSession();
        session.close();

    }
    public void deleteMovie(long movieId){

        System.out.println("Deleting movie by Id"+movieId);
        Session session= DBConfig.getSession();
        session.close();
    }

    List<MovieEntity> getMovieByStatus(MovieStatus status){
        String selectMovieByStatusHql="from MovieEntity mov where mov.status=:status";

        Session session= DBConfig.getSession();

        Query<MovieEntity> query= session.createQuery(selectMovieByStatusHql,MovieEntity.class);
        query.setParameter("status",status);
        Transaction transaction= session.beginTransaction();


       List<MovieEntity> resultList= query.getResultList();
        return   resultList;


    }

    MovieEntity getMovieByTitle(String title){
        String selectMovieByTitleHql="from MovieEntity where title=:title";
        Session session= DBConfig.getSession();

        Query<MovieEntity> query= session.createQuery(selectMovieByTitleHql);
        query.setParameter("title",title);

        Transaction transaction= session.beginTransaction();

        MovieEntity movieEntity= query.uniqueResult();
        transaction.commit();
        session.close();


        return movieEntity;

    }
}
