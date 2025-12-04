package com.jspiders.users;

import com.jspiders.dao.MovieDaoImpl;
import com.jspiders.dto.MovieDto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import com.jspiders.service.MovieServiceImpl;

import java.util.Scanner;

public class AdminServiceImpl implements AdminService{
    @Override
    public void createMovie() {
        System.out.println("creating movie");
        try{
            MovieServiceImpl movieService = new MovieServiceImpl();
            MovieDto movieDto = new MovieDto();

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter movie title: ");
            String title = sc.next();
            movieDto.setTitle(title);

            System.out.println("Enter movie duration: ");
            Integer duration = sc.nextInt();
            movieDto.setDuration(duration);
            movieDto.setCertification("U");

            System.out.println("Enter movie language: ");
            String language = sc.next();
            movieDto.setLanguage(language);

            //default available on first adding movie
            movieDto.setStatus(MovieStatus.AvAILABLE);

            //will be set dynamically in springs
            movieDto.setCreatedBy(301l);

            System.out.println();
            System.out.println(".........verify movie details......... ");
            System.out.println(movieDto);
            System.out.println(".........verify movie details......... ");
            System.out.println();

             System.out.println("movie created successfully");
        }
        catch(Exception e){
            System.err.println("movie created failed");
            e.printStackTrace();
        }
    }
}
