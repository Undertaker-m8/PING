package fr.osmause.controller;

import fr.osmause.model.ContentSection;
import fr.osmause.model.SiteConfig;
import fr.osmause.repository.ContentRepository;
import fr.osmause.repository.SiteConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
@CrossOrigin(origins = "http://localhost:5173")
public class ContentController {
    
    @Autowired
    private ContentRepository contentRepository; // CORRECTION: minuscule "contentRepository"
    
    @Autowired
    private SiteConfigRepository siteConfigRepository;
    
    // ========== HEALTH CHECK ==========
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "OSMAUSIA Content API");
        return ResponseEntity.ok(response);
    }
    
    // ========== CONTENT SECTIONS ==========
    
    // GET par page et section
    @GetMapping("/page/{page}/section/{section}/lang/{lang}")
    public ResponseEntity<ContentSection> getContentSection(
            @PathVariable String page,
            @PathVariable String section,
            @PathVariable String lang) {
        
        Optional<ContentSection> content = contentRepository // CORRECTION: minuscule
                .findByPageAndSectionAndLang(page, section, lang);
        
        return content.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // GET toutes les sections d'une page
    @GetMapping("/page/{page}/lang/{lang}")
    public ResponseEntity<List<ContentSection>> getPageContent(
            @PathVariable String page,
            @PathVariable String lang) {
        
        List<ContentSection> content = contentRepository // CORRECTION: minuscule
                .findByPageAndLang(page, lang);
        
        return ResponseEntity.ok(content);
    }
    
    // GET toutes les valeurs (pour la section "values")
    @GetMapping("/values/lang/{lang}")
    public ResponseEntity<List<ContentSection>> getValues(@PathVariable String lang) {
        List<ContentSection> values = contentRepository // CORRECTION: minuscule
                .findBySectionAndLang("value", lang);
        return ResponseEntity.ok(values);
    }
    
    // UPDATE section
    @PutMapping("/section/{id}")
    public ResponseEntity<ContentSection> updateSection(
            @PathVariable Long id,
            @RequestBody ContentSection updatedSection) {
        
        return contentRepository.findById(id) // CORRECTION: minuscule
                .map(section -> {
                    // Mettre à jour les champs
                    if (updatedSection.getTitle() != null) 
                        section.setTitle(updatedSection.getTitle());
                    if (updatedSection.getSubtitle() != null) 
                        section.setSubtitle(updatedSection.getSubtitle());
                    if (updatedSection.getDescription() != null) 
                        section.setDescription(updatedSection.getDescription());
                    if (updatedSection.getButtonText() != null) 
                        section.setButtonText(updatedSection.getButtonText());
                    if (updatedSection.getButtonLink() != null) 
                        section.setButtonLink(updatedSection.getButtonLink());
                    if (updatedSection.getBackgroundColor() != null) 
                        section.setBackgroundColor(updatedSection.getBackgroundColor());
                    if (updatedSection.getTextColor() != null) 
                        section.setTextColor(updatedSection.getTextColor());
                    if (updatedSection.getButtonColor() != null) 
                        section.setButtonColor(updatedSection.getButtonColor());
                    if (updatedSection.getImageUrl() != null) 
                        section.setImageUrl(updatedSection.getImageUrl());
                    if (updatedSection.getIconClass() != null) 
                        section.setIconClass(updatedSection.getIconClass());
                    if (updatedSection.getValuesJson() != null) 
                        section.setValuesJson(updatedSection.getValuesJson());
                    
                    section.setUpdatedAt(java.time.LocalDateTime.now());
                    return ResponseEntity.ok(contentRepository.save(section)); // CORRECTION: minuscule
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    // CREATE nouvelle section
    @PostMapping("/section")
    public ResponseEntity<ContentSection> createSection(@RequestBody ContentSection newSection) {
        newSection.setCreatedAt(java.time.LocalDateTime.now());
        newSection.setUpdatedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(contentRepository.save(newSection)); // CORRECTION: minuscule
    }
    
    // ========== SITE CONFIG (Logo, couleurs) ==========
    
    // GET toutes les configurations
    @GetMapping("/config")
    public ResponseEntity<List<SiteConfig>> getAllConfig() {
        return ResponseEntity.ok(siteConfigRepository.findAll());
    }
    
    // GET config par clé
    @GetMapping("/config/{key}")
    public ResponseEntity<SiteConfig> getConfig(@PathVariable String key) {
        Optional<SiteConfig> config = siteConfigRepository.findByConfigKey(key);
        return config.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // UPDATE config
    @PutMapping("/config/{key}")
    public ResponseEntity<SiteConfig> updateConfig(
            @PathVariable String key,
            @RequestBody SiteConfig updatedConfig) {
        
        return siteConfigRepository.findByConfigKey(key)
                .map(config -> {
                    config.setConfigValue(updatedConfig.getConfigValue());
                    config.setUpdatedAt(java.time.LocalDateTime.now());
                    return ResponseEntity.ok(siteConfigRepository.save(config));
                })
                .orElseGet(() -> {
                    // Créer si n'existe pas
                    updatedConfig.setConfigKey(key);
                    updatedConfig.setCreatedAt(java.time.LocalDateTime.now());
                    updatedConfig.setUpdatedAt(java.time.LocalDateTime.now());
                    return ResponseEntity.ok(siteConfigRepository.save(updatedConfig));
                });
    }
    
    // ========== BULK OPERATIONS ==========
    
    // UPDATE toutes les sections d'une page - CORRECTION: Changé en DELETE/CREATE
    @PutMapping("/page/{page}/lang/{lang}")
    public ResponseEntity<List<ContentSection>> updatePageContent(
            @PathVariable String page,
            @PathVariable String lang,
            @RequestBody List<ContentSection> updatedSections) {
        
        // Supprimer les anciennes sections
        contentRepository.deleteByPageAndLang(page, lang); // CORRECTION: minuscule
        
        // Ajouter les nouvelles
        updatedSections.forEach(section -> {
            section.setPage(page);
            section.setLang(lang); // CORRECTION: setLang() au lieu de setLanguage()
            section.setCreatedAt(java.time.LocalDateTime.now());
            section.setUpdatedAt(java.time.LocalDateTime.now());
        });
        
        List<ContentSection> saved = contentRepository.saveAll(updatedSections); // CORRECTION: minuscule
        return ResponseEntity.ok(saved);
    }
    
    // GET tout le contenu (pour l'admin)
    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllContent() {
        Map<String, Object> response = new HashMap<>();
        response.put("sections", contentRepository.findAll()); // CORRECTION: minuscule
        response.put("config", siteConfigRepository.findAll());
        return ResponseEntity.ok(response);
    }
}