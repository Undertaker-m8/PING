package fr.osmause.controller;

import fr.osmause.model.ImageConfig;
import fr.osmause.service.ImageConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/image-config")
@CrossOrigin(origins = "http://localhost:3000")
public class ImageConfigController {
    
    @Autowired
    private ImageConfigService service;
    
    @GetMapping("/{imageName}")
    public ImageConfig getConfig(@PathVariable String imageName) {
        return service.getConfig(imageName);
    }
    
    @PutMapping("/{imageName}")
    public ImageConfig updateConfig(@PathVariable String imageName, 
                                    @RequestBody ImageConfig config) {
        return service.updateConfig(imageName, config);
    }
}