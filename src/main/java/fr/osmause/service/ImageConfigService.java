package fr.osmause.service;

import fr.osmause.model.ImageConfig;
import fr.osmause.repository.ImageConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ImageConfigService {
    
    @Autowired
    private ImageConfigRepository repository;
    
    public ImageConfig getConfig(String imageName) {
        Optional<ImageConfig> config = repository.findByImageName(imageName);
        return config.orElseGet(() -> createDefaultConfig(imageName));
    }
    
    public ImageConfig updateConfig(String imageName, ImageConfig newConfig) {
        Optional<ImageConfig> existing = repository.findByImageName(imageName);
        
        if (existing.isPresent()) {
            ImageConfig config = existing.get();
            config.setTitleText(newConfig.getTitleText());
            config.setSubtitleText(newConfig.getSubtitleText());
            config.setDescriptionText(newConfig.getDescriptionText());
            config.setBackgroundColor(newConfig.getBackgroundColor());
            config.setTextColor(newConfig.getTextColor());
            config.setUpdatedAt(LocalDateTime.now());
            return repository.save(config);
        } else {
            ImageConfig config = new ImageConfig();
            config.setImageName(imageName);
            config.setTitleText(newConfig.getTitleText());
            config.setSubtitleText(newConfig.getSubtitleText());
            config.setDescriptionText(newConfig.getDescriptionText());
            config.setBackgroundColor(newConfig.getBackgroundColor());
            config.setTextColor(newConfig.getTextColor());
            config.setIsActive(true);
            config.setCreatedAt(LocalDateTime.now());
            config.setUpdatedAt(LocalDateTime.now());
            return repository.save(config);
        }
    }
    
    private ImageConfig createDefaultConfig(String imageName) {
        ImageConfig config = new ImageConfig();
        config.setImageName(imageName);
        config.setTitleText("Titre par défaut");
        config.setSubtitleText("Sous-titre par défaut");
        config.setDescriptionText("Description par défaut");
        config.setBackgroundColor("#FFFFFF");
        config.setTextColor("#000000");
        config.setIsActive(true);
        config.setCreatedAt(LocalDateTime.now());
        config.setUpdatedAt(LocalDateTime.now());
        return config;
    }
}