package fr.osmause.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "site_config")
public class SiteConfig {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "config_key", nullable = false, unique = true)
    private String configKey;
    
    @Column(name = "config_value", columnDefinition = "TEXT")
    private String configValue;
    
    @Column(name = "config_type")
    private String configType; // "text", "color", "image", "json", "boolean", "number"
    
    @Column(name = "category")
    private String category; // "general", "appearance", "seo", "social", "advanced"
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "display_order")
    private Integer displayOrder = 0;
    
    @Column(name = "is_public")
    private Boolean isPublic = false; // Si accessible via API publique
    
    @Column(name = "is_editable")
    private Boolean isEditable = true;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructeurs
    public SiteConfig() {}
    
    public SiteConfig(String configKey, String configValue, String configType) {
        this.configKey = configKey;
        this.configValue = configValue;
        this.configType = configType;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getConfigKey() { return configKey; }
    public void setConfigKey(String configKey) { this.configKey = configKey; }
    
    public String getConfigValue() { return configValue; }
    public void setConfigValue(String configValue) { this.configValue = configValue; }
    
    public String getConfigType() { return configType; }
    public void setConfigType(String configType) { this.configType = configType; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }
    
    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
    
    public Boolean getIsEditable() { return isEditable; }
    public void setIsEditable(Boolean isEditable) { this.isEditable = isEditable; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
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
        if (isPublic == null) {
            isPublic = false;
        }
        if (isEditable == null) {
            isEditable = true;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return String.format(
            "SiteConfig{id=%d, key='%s', type='%s', value='%s'}",
            id, configKey, configType, 
            configValue != null && configValue.length() > 20 
                ? configValue.substring(0, 20) + "..." 
                : configValue
        );
    }
    
    // Méthodes utilitaires
    public boolean isImageType() {
        return "image".equalsIgnoreCase(configType);
    }
    
    public boolean isColorType() {
        return "color".equalsIgnoreCase(configType);
    }
    
    public boolean isJsonType() {
        return "json".equalsIgnoreCase(configType);
    }
    
    public boolean isBooleanType() {
        return "boolean".equalsIgnoreCase(configType);
    }
    
    // Builder pattern
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private final SiteConfig siteConfig;
        
        private Builder() {
            siteConfig = new SiteConfig();
        }
        
        public Builder key(String key) {
            siteConfig.configKey = key;
            return this;
        }
        
        public Builder value(String value) {
            siteConfig.configValue = value;
            return this;
        }
        
        public Builder type(String type) {
            siteConfig.configType = type;
            return this;
        }
        
        public Builder category(String category) {
            siteConfig.category = category;
            return this;
        }
        
        public Builder description(String description) {
            siteConfig.description = description;
            return this;
        }
        
        public Builder publicAccess(boolean isPublic) {
            siteConfig.isPublic = isPublic;
            return this;
        }
        
        public SiteConfig build() {
            siteConfig.onCreate();
            return siteConfig;
        }
    }
}