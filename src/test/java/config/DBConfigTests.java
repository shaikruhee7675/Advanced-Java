package config;

import org.hibernate.Session;

public class DBConfigTests {

        public static void main(String[] args) {

            testDbConnection();
        }

        public static void testDbConnection()
        {
            System.out.println("Testing DB Connection");
            try {
                Session session=DBConfig.getSession();
                DBConfig.getSession();
                DBConfig.shutdown();
                System.out.println("✅ Test DB PASSED");
            }
            catch (Exception ex) {
                System.err.println("❌ Test DB FAILED");
                ex.printStackTrace();
            }

        }

    }

