package fr.osmause.service;

import fr.osmause.dto.ContentDTO;
import fr.osmause.model.ContentSection;
import fr.osmause.repository.ContentRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ContentService {
    
    private final ContentRepository contentRepository;
    
    public ContentService(ContentRepository contentRepository) {
        this.contentRepository = contentRepository;
        initializeDefaultContent();
    }
    
    public Map<String, List<ContentDTO>> getPageContent(String page, String language) {
        List<ContentSection> sections = contentRepository.findByPageAndLang(page, language);
        
        if (sections.isEmpty()) {
            return getDefaultContent();
        }
        
        // Grouper par section
        return sections.stream()
                .collect(Collectors.groupingBy(
                    ContentSection::getSection,
                    Collectors.mapping(this::convertToDTO, Collectors.toList())
                ));
    }
    
    public ContentSection createOrUpdateContent(String page, String language, String section, ContentDTO contentDTO) {
        // CORRECTION ICI : Utilisez findByPageAndSectionAndLang (pas findByPageAndLanguageAndSection)
        Optional<ContentSection> existingOpt = contentRepository.findByPageAndSectionAndLang(page, section, language);
        
        if (existingOpt.isPresent()) {
            // Mise à jour
            ContentSection toUpdate = existingOpt.get();
            updateEntityFromDTO(toUpdate, contentDTO);
            return contentRepository.save(toUpdate);
        } else {
            // Création
            ContentSection newSection = new ContentSection(page, section, language);
            updateEntityFromDTO(newSection, contentDTO);
            return contentRepository.save(newSection);
        }
    }
    
    // Nouvelle méthode pour mettre à jour une section spécifique
    public ContentSection updateSection(Long id, ContentDTO contentDTO) {
        return contentRepository.findById(id)
                .map(section -> {
                    updateEntityFromDTO(section, contentDTO);
                    return contentRepository.save(section);
                })
                .orElseThrow(() -> new RuntimeException("Section non trouvée avec l'id: " + id));
    }
    
    // Nouvelle méthode pour créer une nouvelle section
    public ContentSection createSection(ContentSection contentSection) {
        contentSection.setCreatedAt(java.time.LocalDateTime.now());
        contentSection.setUpdatedAt(java.time.LocalDateTime.now());
        return contentRepository.save(contentSection);
    }
    
    // Nouvelle méthode pour récupérer toutes les sections
    public List<ContentSection> getAllSections() {
        return contentRepository.findAll();
    }
    
    // Nouvelle méthode pour récupérer les valeurs (sections de type "value")
    public List<ContentSection> getValues(String lang) {
        return contentRepository.findBySectionAndLang("value", lang);
    }
    
    private ContentDTO convertToDTO(ContentSection section) {
        ContentDTO dto = new ContentDTO();
        dto.setTitle(section.getTitle());
        dto.setSubtitle(section.getSubtitle());
        dto.setDescription(section.getDescription());
        dto.setButtonText(section.getButtonText());
        dto.setButtonLink(section.getButtonLink());
        dto.setBackgroundColor(section.getBackgroundColor());
        dto.setSubtitleText(section.getSubtitleText());
        dto.setTextColor(section.getTextColor());
        dto.setButtonColor(section.getButtonColor());
        dto.setImageUrl(section.getImageUrl());
        dto.setIconClass(section.getIconClass());
        dto.setValuesJson(section.getValuesJson());
        return dto;
    }
    
    private void updateEntityFromDTO(ContentSection entity, ContentDTO dto) {
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getSubtitle() != null) entity.setSubtitle(dto.getSubtitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getButtonText() != null) entity.setButtonText(dto.getButtonText());
        if (dto.getButtonLink() != null) entity.setButtonLink(dto.getButtonLink());
        if (dto.getBackgroundColor() != null) entity.setBackgroundColor(dto.getBackgroundColor());
        if (dto.getSubtitleText() != null) entity.setSubtitleText(dto.getSubtitleText());
        if (dto.getTextColor() != null) entity.setTextColor(dto.getTextColor());
        if (dto.getButtonColor() != null) entity.setButtonColor(dto.getButtonColor());
        if (dto.getImageUrl() != null) entity.setImageUrl(dto.getImageUrl());
        if (dto.getIconClass() != null) entity.setIconClass(dto.getIconClass());
        if (dto.getValuesJson() != null) entity.setValuesJson(dto.getValuesJson());
    }
    
    public void initializeDefaultContent() {
        if (contentRepository.count() == 0) {
            System.out.println("Initialisation du contenu par défaut...");
            
            // Hero section français
            ContentSection heroFr = new ContentSection("home", "hero", "fr");
            heroFr.setTitle("Voyagez avec");
            heroFr.setSubtitle("conscience");
            heroFr.setDescription("Découvrez des expériences de voyage régénératives qui respectent les populations locales et les écosystèmes.");
            heroFr.setBackgroundColor("#0a2e24");
            heroFr.setTextColor("#ffffff");
            contentRepository.save(heroFr);
            
            // CTA section français
            ContentSection ctaFr = new ContentSection("home", "cta", "fr");
            ctaFr.setTitle("Vous êtes un partenaire régénératif ?");
            ctaFr.setDescription("Rejoignez notre communauté de prestataires engagés et proposez vos expériences éthiques à des voyageurs en quête de sens.");
            ctaFr.setButtonText("Devenir partenaire");
            ctaFr.setButtonLink("/register/partner");
            ctaFr.setBackgroundColor("#0d3b2a");
            ctaFr.setTextColor("#ffffff");
            contentRepository.save(ctaFr);
            
            // Filters section français
            ContentSection filtersFr = new ContentSection("home", "filters_title", "fr");
            filtersFr.setTitle("Explorez par valeurs");
            filtersFr.setSubtitle("Filtrez selon vos convictions éthiques");
            contentRepository.save(filtersFr);
            
            // Valeurs par défaut
            createDefaultValues();
            
            System.out.println("✅ Contenu par défaut initialisé");
        }
    }
    
    private void createDefaultValues() {
        // Nature
        ContentSection nature = new ContentSection("home", "value", "fr");
        nature.setTitle("Nature");
        nature.setDescription("Écotourisme, randonnées, préservation de la biodiversité");
        nature.setIconClass("fas fa-leaf");
        nature.setBackgroundColor("#e8f5e9");
        nature.setTextColor("#1b5e20");
        nature.setDisplayOrder(1);
        contentRepository.save(nature);
        
        // Social
        ContentSection social = new ContentSection("home", "value", "fr");
        social.setTitle("Social");
        social.setDescription("Communautés locales, commerce équitable, économie circulaire");
        social.setIconClass("fas fa-users");
        social.setBackgroundColor("#fff3e0");
        social.setTextColor("#e65100");
        social.setDisplayOrder(2);
        contentRepository.save(social);
        
        // Culture
        ContentSection culture = new ContentSection("home", "value", "fr");
        culture.setTitle("Culture");
        culture.setDescription("Artisanat traditionnel, gastronomie locale, patrimoine vivant");
        culture.setIconClass("fas fa-landmark");
        culture.setBackgroundColor("#f3e5f5");
        culture.setTextColor("#4a148c");
        culture.setDisplayOrder(3);
        contentRepository.save(culture);
    }
    
    private Map<String, List<ContentDTO>> getDefaultContent() {
        Map<String, List<ContentDTO>> content = new HashMap<>();
        
        // Hero default
        ContentDTO hero = new ContentDTO();
        hero.setTitle("Voyagez avec");
        hero.setSubtitle("conscience");
        hero.setDescription("Découvrez des expériences de voyage régénératives qui respectent les populations locales et les écosystèmes.");
        hero.setBackgroundColor("#0a2e24");
        hero.setTextColor("#ffffff");
        content.put("hero", Collections.singletonList(hero));
        
        // CTA default
        ContentDTO cta = new ContentDTO();
        cta.setTitle("Vous êtes un partenaire régénératif ?");
        cta.setDescription("Rejoignez notre communauté de prestataires engagés et proposez vos expériences éthiques à des voyageurs en quête de sens.");
        cta.setButtonText("Devenir partenaire");
        cta.setButtonLink("/register/partner");
        cta.setBackgroundColor("#0d3b2a");
        cta.setTextColor("#ffffff");
        content.put("cta", Collections.singletonList(cta));
        
        // Filters default
        ContentDTO filters = new ContentDTO();
        filters.setTitle("Explorez par valeurs");
        filters.setSubtitle("Filtrez selon vos convictions éthiques");
        content.put("filters_title", Collections.singletonList(filters));
        
        return content;
    }
}