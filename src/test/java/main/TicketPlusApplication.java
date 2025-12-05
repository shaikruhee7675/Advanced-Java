package main;

import com.jspiders.users.AdminServiceImpl;

import java.util.Scanner;

public class TicketPlusApplication {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("========WELCOME TO THE TICKET PLUS APPLICATION===========");
        System.out.println("Select User Type");
        System.out.println("1.Admin\n"+"2.Customer"+"Any key for Exit");
        Integer user=sc.nextInt();
        switch(user){
                    case 1: System.out.println("ADMIN");
                    AdminServiceImpl adminService = new AdminServiceImpl();
                        System.out.println("1.Add Movie\n"+"2.Add Show\n"+"Any key for Exit");
                        Integer adminOptn=sc.nextInt();
                        switch(adminOptn){
                            case 1: System.out.println("Add Movie");
                            break;
                            case 2: System.out.println("Add Show");
                            break;
                            default: System.exit(0);
                        }

        }
        System.out.println("=======thanks visit again========");

    }
}
