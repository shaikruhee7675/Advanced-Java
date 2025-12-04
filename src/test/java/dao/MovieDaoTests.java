package dao;

import com.jspiders.dao.MovieDaoImpl;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public class MovieDaoTests {
    public static void main(String[] args) {
//        testAddMovie();
        testGetMovieByStatus();
//        testGetMovieByTitle();

    }
 public static void testAddMovie() {

     System.out.println("testing add movie");
     try {
         MovieDaoImpl movieDao = new MovieDaoImpl();
         MovieEntity movieEntity = new MovieEntity();
         movieEntity.setTitle("Movie-1");
         movieEntity.setDuration(120);
         movieEntity.setCertification("U");
         movieEntity.setLanguage("English");
         movieEntity.setStatus(MovieStatus.AvAILABLE);
         movieDao.addMovie(movieEntity);

         System.out.println("add movie test passed");
     } catch (Exception e) {
         System.err.println("add movie test failed");
         e.printStackTrace();
     }
 }
        public static void testGetMovieByStatus() {
            System.out.println(" get movie status");
            try {
                MovieDaoImpl movieDao = new MovieDaoImpl();
                List<MovieEntity>movieByStatusList=movieDao.getMovieByStatus(MovieStatus.AvAILABLE);
                for(MovieEntity mov:movieByStatusList){
                    System.out.println(mov);

                }


                System.out.println("get movie by status test passed");
            } catch (Exception e) {
                System.err.println("get movie by status test failed");
                e.printStackTrace();
            }
        }
        public static void testGetMovieByTitle(String title) {
            System.out.println("get movie by title");
            try {
                MovieDaoImpl movieDao = new MovieDaoImpl();
                MovieEntity movieEntity=movieDao.getMovieByTitle("movie-1");
                System.out.println(movieEntity);
                System.out.println("get movie by title test passed");
            }
        catch (Exception e) {
                System.err.println("get movie by title test failed");
                e.printStackTrace();
            }
        }


 }

