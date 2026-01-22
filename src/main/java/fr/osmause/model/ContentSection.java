package fr.osmause.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "content_sections")
public class ContentSection {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String page;
    
    @Column(nullable = false)
    private String section;
    
    @Column(nullable = false)
    private String lang; // CHANGÉ: "language" → "lang"
    
    @Column(columnDefinition = "TEXT")
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String subtitle;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "button_text")
    private String buttonText;
    
    @Column(name = "button_link")
    private String buttonLink;
    
    @Column(name = "background_color")
    private String backgroundColor;
    
    @Column(name = "text_color")
    private String textColor;
    
    @Column(name = "button_color")
    private String buttonColor;
    
    @Column(name = "button_text_color")
    private String buttonTextColor;
    
    @Column(name = "subtitle_text")
    private String subtitleText;
    
    // NOUVEAUX CHAMPS POUR IMAGES ET VALEURS
    @Column(name = "image_url", length = 1000)
    private String imageUrl;
    
    @Column(name = "icon_class")
    private String iconClass;
    
    @Column(name = "icon_color")
    private String iconColor;
    
    @Column(name = "values_json", columnDefinition = "TEXT")
    private String valuesJson;
    
    @Column(name = "image_position")
    private String imagePosition; // "left", "right", "top", "bottom", "background"
    
    @Column(name = "image_alt")
    private String imageAlt;
    
    @Column(name = "display_order")
    private Integer displayOrder = 0;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    @Column(name = "css_class")
    private String cssClass;
    
    @Column(name = "custom_css", columnDefinition = "TEXT")
    private String customCss;
    
    @Column(name = "redirect_url")
    private String redirectUrl;
    
    @Column(name = "target_blank")
    private Boolean targetBlank = false;
    
    @Column(name = "metadata_json", columnDefinition = "TEXT")
    private String metadataJson;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructeurs
    public ContentSection() {}
    
    public ContentSection(String page, String section, String lang) {
        this.page = page;
        this.section = section;
        this.lang = lang;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters et Setters pour tous les champs
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPage() { return page; }
    public void setPage(String page) { this.page = page; }
    
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    
    public String getLang() { return lang; } // CHANGÉ: getLanguage() → getLang()
    public void setLang(String lang) { this.lang = lang; } // CHANGÉ: setLanguage() → setLang()
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getButtonText() { return buttonText; }
    public void setButtonText(String buttonText) { this.buttonText = buttonText; }
    
    public String getButtonLink() { return buttonLink; }
    public void setButtonLink(String buttonLink) { this.buttonLink = buttonLink; }
    
    public String getBackgroundColor() { return backgroundColor; }
    public void setBackgroundColor(String backgroundColor) { this.backgroundColor = backgroundColor; }
    
    public String getTextColor() { return textColor; }
    public void setTextColor(String textColor) { this.textColor = textColor; }
    
    public String getButtonColor() { return buttonColor; }
    public void setButtonColor(String buttonColor) { this.buttonColor = buttonColor; }
    
    public String getButtonTextColor() { return buttonTextColor; }
    public void setButtonTextColor(String buttonTextColor) { this.buttonTextColor = buttonTextColor; }
    
    public String getSubtitleText() { return subtitleText; }
    public void setSubtitleText(String subtitleText) { this.subtitleText = subtitleText; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public String getIconClass() { return iconClass; }
    public void setIconClass(String iconClass) { this.iconClass = iconClass; }
    
    public String getIconColor() { return iconColor; }
    public void setIconColor(String iconColor) { this.iconColor = iconColor; }
    
    public String getValuesJson() { return valuesJson; }
    public void setValuesJson(String valuesJson) { this.valuesJson = valuesJson; }
    
    public String getImagePosition() { return imagePosition; }
    public void setImagePosition(String imagePosition) { this.imagePosition = imagePosition; }
    
    public String getImageAlt() { return imageAlt; }
    public void setImageAlt(String imageAlt) { this.imageAlt = imageAlt; }
    
    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public String getCssClass() { return cssClass; }
    public void setCssClass(String cssClass) { this.cssClass = cssClass; }
    
    public String getCustomCss() { return customCss; }
    public void setCustomCss(String customCss) { this.customCss = customCss; }
    
    public String getRedirectUrl() { return redirectUrl; }
    public void setRedirectUrl(String redirectUrl) { this.redirectUrl = redirectUrl; }
    
    public Boolean getTargetBlank() { return targetBlank; }
    public void setTargetBlank(Boolean targetBlank) { this.targetBlank = targetBlank; }
    
    public String getMetadataJson() { return metadataJson; }
    public void setMetadataJson(String metadataJson) { this.metadataJson = metadataJson; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Méthodes utilitaires
    public boolean hasImage() {
        return imageUrl != null && !imageUrl.trim().isEmpty();
    }
    
    public boolean hasIcon() {
        return iconClass != null && !iconClass.trim().isEmpty();
    }
    
    public boolean hasButton() {
        return buttonText != null && !buttonText.trim().isEmpty();
    }
    
    public boolean hasBackgroundColor() {
        return backgroundColor != null && !backgroundColor.trim().isEmpty();
    }
    
    public boolean isHeroSection() {
        return "hero".equalsIgnoreCase(section);
    }
    
    public boolean isValueSection() {
        return "value".equalsIgnoreCase(section);
    }
    
    public boolean isCTASection() {
        return "cta".equalsIgnoreCase(section);
    }
    
    // Callbacks JPA
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        updatedAt = LocalDateTime.now();
        
        // Valeurs par défaut
        if (displayOrder == null) {
            displayOrder = 0;
        }
        if (isActive == null) {
            isActive = true;
        }
        if (targetBlank == null) {
            targetBlank = false;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return String.format(
            "ContentSection{id=%d, page='%s', section='%s', lang='%s', title='%s', active=%s}",
            id, page, section, lang, title, isActive
        );
    }
    
    // Builder pattern pour faciliter la création
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private final ContentSection contentSection;
        
        private Builder() {
            contentSection = new ContentSection();
        }
        
        public Builder page(String page) {
            contentSection.page = page;
            return this;
        }
        
        public Builder section(String section) {
            contentSection.section = section;
            return this;
        }
        
        public Builder lang(String lang) { // CHANGÉ: language() → lang()
            contentSection.lang = lang;
            return this;
        }
        
        public Builder title(String title) {
            contentSection.title = title;
            return this;
        }
        
        public Builder subtitle(String subtitle) {
            contentSection.subtitle = subtitle;
            return this;
        }
        
        public Builder description(String description) {
            contentSection.description = description;
            return this;
        }
        
        public Builder backgroundColor(String color) {
            contentSection.backgroundColor = color;
            return this;
        }
        
        public Builder textColor(String color) {
            contentSection.textColor = color;
            return this;
        }
        
        public Builder imageUrl(String imageUrl) {
            contentSection.imageUrl = imageUrl;
            return this;
        }
        
        public Builder iconClass(String iconClass) {
            contentSection.iconClass = iconClass;
            return this;
        }
        
        public Builder displayOrder(Integer order) {
            contentSection.displayOrder = order;
            return this;
        }
        
        public Builder active(Boolean active) {
            contentSection.isActive = active;
            return this;
        }
        
        public ContentSection build() {
            contentSection.onCreate(); // Pour initialiser les dates
            return contentSection;
        }
    }
}