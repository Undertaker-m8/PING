package fr.osmause.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "image_configs")
public class ImageConfig {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "image_name", unique = true, nullable = false)
    private String imageName;
    
    @Column(name = "title_text", columnDefinition = "TEXT")
    private String titleText;
    
    @Column(name = "subtitle_text", columnDefinition = "TEXT")
    private String subtitleText;
    
    @Column(name = "description_text", columnDefinition = "TEXT")
    private String descriptionText;
    
    @Column(name = "background_color", length = 20)
    private String backgroundColor;
    
    @Column(name = "text_color", length = 20)
    private String textColor;
    
    @Column(name = "page_name")
    private String pageName;
    
    @Column(name = "component_name")
    private String componentName;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructeur par défaut
    public ImageConfig() {
    }
    
    // Constructeur avec paramètres
    public ImageConfig(String imageName, String titleText, String subtitleText, 
                      String descriptionText, String backgroundColor, String textColor) {
        this.imageName = imageName;
        this.titleText = titleText;
        this.subtitleText = subtitleText;
        this.descriptionText = descriptionText;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // GETTERS
    public Long getId() { return id; }
    public String getImageName() { return imageName; }
    public String getTitleText() { return titleText; }
    public String getSubtitleText() { return subtitleText; }
    public String getDescriptionText() { return descriptionText; }
    public String getBackgroundColor() { return backgroundColor; }
    public String getTextColor() { return textColor; }
    public String getPageName() { return pageName; }
    public String getComponentName() { return componentName; }
    public Boolean getIsActive() { return isActive; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    
    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setImageName(String imageName) { this.imageName = imageName; }
    public void setTitleText(String titleText) { this.titleText = titleText; }
    public void setSubtitleText(String subtitleText) { this.subtitleText = subtitleText; }
    public void setDescriptionText(String descriptionText) { this.descriptionText = descriptionText; }
    public void setBackgroundColor(String backgroundColor) { this.backgroundColor = backgroundColor; }
    public void setTextColor(String textColor) { this.textColor = textColor; }
    public void setPageName(String pageName) { this.pageName = pageName; }
    public void setComponentName(String componentName) { this.componentName = componentName; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}