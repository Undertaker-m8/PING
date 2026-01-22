package fr.osmause.runner;

import fr.osmause.service.ContentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final ContentService contentService;
    
    public DataInitializer(ContentService contentService) {
        this.contentService = contentService;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Initialiser le contenu par défaut
        contentService.initializeDefaultContent();
    }
}