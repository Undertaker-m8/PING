package fr.osmause;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OsmausiaApplication {

    public static void main(String[] args) {
        SpringApplication.run(OsmausiaApplication.class, args);
        
        System.out.println("========================================");
        System.out.println("  OSMAUSIA BACKEND");
        System.out.println("========================================");
        System.out.println("✅ API: http://localhost:8080/api");
        System.out.println("✅ H2 Console: http://localhost:8080/h2-console");
        System.out.println("✅ Frontend: http://localhost:5173");
        System.out.println("ℹ️  Pour l'Admin GUI : lancez AdminAppLauncher");
        System.out.println("========================================");
    }
}