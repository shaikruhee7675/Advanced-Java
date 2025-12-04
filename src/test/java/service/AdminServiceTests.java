package service;

import com.jspiders.users.AdminService;
import com.jspiders.users.AdminServiceImpl;

public class AdminServiceTests {
    public static void main(String[] args) {

        createMovieTest();
    }

    private static void createMovieTest() {
        System.out.println("Testing Add movie");
        try{
            AdminServiceImpl adminService = new AdminServiceImpl();
            adminService.createMovie();
            System.out.println("ADMIN-create movie test passed");
        }
        catch(Exception e){
            System.err.println("ADMIN-create movie test failed");
            e.printStackTrace();
        }
    }
}
