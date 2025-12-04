package dao;

import com.jspiders.dao.AuditoriumDaoImpl;
import com.jspiders.entity.AuditoriumEntity;

public class AudiDaoTests {
    public static void main(String[] args) {
        testAddAuditorium();

    }
    public static void testAddAuditorium(){
        System.out.println("testing add auditorium");
        try{
            AuditoriumDaoImpl audiDao = new AuditoriumDaoImpl();
            AuditoriumEntity auditoriumEntity= new AuditoriumEntity();

            auditoriumEntity.setName("Audi-1");
            auditoriumEntity.setSeatCols(20);
            auditoriumEntity.setSeatRows(50);

            audiDao.addAuditorium(auditoriumEntity);

            System.out.println("add show test passed");
        }
        catch(Exception e){
            System.err.println("add show test failed");
            e.printStackTrace();
        }
    }
}
