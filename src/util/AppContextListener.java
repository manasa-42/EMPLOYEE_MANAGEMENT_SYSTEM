package util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Application context listener to initialize the database on application startup.
 * This ensures the required tables are created when the application starts.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("\n=== Employee Management System Starting ===\n");
        System.out.println("Initializing database tables...");
        
        try {
            DatabaseInitializer.initializeDatabase();
            System.out.println("✓ Application started successfully!");
        } catch (Exception e) {
            System.err.println("✗ Failed to initialize database:");
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("\n=== Employee Management System Stopped ===\n");
    }
}
