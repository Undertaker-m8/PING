package fr.osmause.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import fr.osmause.model.ImageConfig;
import fr.osmause.service.ImageConfigService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private ImageConfigService imageConfigService;
    
    // Page principale d'administration
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, String> pages = new HashMap<>();
        pages.put("home", "Page d'accueil");
        pages.put("about", "Page À propos");
        pages.put("contact", "Page Contact");
        pages.put("offers", "Page Offres");
        
        model.addAttribute("pages", pages);
        model.addAttribute("activePage", "home");
        return "admin/dashboard";
    }
    
    // Éditeur de contenu pour une page
    @GetMapping("/editor/{pageName}")
    public String pageEditor(@PathVariable String pageName, Model model) {
        // Contenu par défaut pour les sections principales
        Map<String, ImageConfig> defaultSections = new HashMap<>();
        
        // Sections pour la page d'accueil
        if ("home".equals(pageName)) {
            defaultSections.put("hero", createDefaultHeroConfig());
            defaultSections.put("cta", createDefaultCTAConfig());
            defaultSections.put("filters", createDefaultFiltersConfig());
        }
        
        model.addAttribute("pageName", pageName);
        model.addAttribute("pageTitle", getPageTitle(pageName));
        model.addAttribute("sections", defaultSections);
        model.addAttribute("imageConfig", new ImageConfig());
        
        return "admin/editor";
    }
    
    // Sauvegarder les modifications
    @PostMapping("/save")
    public String saveContent(@ModelAttribute ImageConfig config,
                            RedirectAttributes redirectAttributes) {
        try {
            ImageConfig saved = imageConfigService.updateConfig(
                config.getImageName(), 
                config
            );
            
            redirectAttributes.addFlashAttribute("success", 
                "Contenu sauvegardé avec succès !");
            redirectAttributes.addFlashAttribute("config", saved);
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Erreur: " + e.getMessage());
        }
        
        return "redirect:/admin/editor/" + config.getPageName();
    }
    
    // API pour le frontend React (mêmes endpoints que précédemment)
    @RestController
    @RequestMapping("/api/admin")
    @CrossOrigin(origins = "http://localhost:3000")
    public static class AdminApiController {
        
        @Autowired
        private ImageConfigService imageConfigService;
        
        @GetMapping("/content/{pageName}")
        public Map<String, Object> getPageContent(@PathVariable String pageName) {
            Map<String, Object> response = new HashMap<>();
            
            // Récupérer toutes les images pour cette page
            // (À implémenter selon ta logique)
            
            response.put("page", pageName);
            response.put("timestamp", System.currentTimeMillis());
            return response;
        }
        
        @PutMapping("/content/{imageName}")
        public ImageConfig updateContent(@PathVariable String imageName,
                                       @RequestBody ImageConfig config) {
            return imageConfigService.updateConfig(imageName, config);
        }
    }
    
    // Méthodes utilitaires
    private ImageConfig createDefaultHeroConfig() {
        ImageConfig config = new ImageConfig();
        config.setImageName("home_hero");
        config.setPageName("home");
        config.setComponentName("hero");
        config.setTitleText("Voyagez autrement,");
        config.setSubtitleText("Régénérez le monde");
        config.setDescriptionText("Découvrez des expériences uniques qui ont un impact positif...");
        config.setBackgroundColor("#1a3c40");
        config.setTextColor("#ffffff");
        return config;
    }
    
    private ImageConfig createDefaultCTAConfig() {
        ImageConfig config = new ImageConfig();
        config.setImageName("home_cta");
        config.setPageName("home");
        config.setComponentName("cta");
        config.setTitleText("Vous êtes un partenaire régénératif ?");
        config.setDescriptionText("Rejoignez notre communauté...");
        config.setBackgroundColor("#2a5c45");
        config.setTextColor("#ffffff");
        return config;
    }
    
    private ImageConfig createDefaultFiltersConfig() {
        ImageConfig config = new ImageConfig();
        config.setImageName("home_filters");
        config.setPageName("home");
        config.setComponentName("filters");
        config.setTitleText("Explorez par valeurs");
        config.setBackgroundColor("#f8f9fa");
        config.setTextColor("#333333");
        return config;
    }
    
    private String getPageTitle(String pageName) {
        switch (pageName) {
            case "home": return "Page d'accueil";
            case "about": return "Page À propos";
            case "contact": return "Page Contact";
            case "offers": return "Page Offres";
            default: return "Page " + pageName;
        }
    }
}