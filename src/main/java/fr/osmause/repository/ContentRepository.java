package fr.osmause.repository;

import fr.osmause.model.ContentSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContentRepository extends JpaRepository<ContentSection, Long> {
    
    Optional<ContentSection> findByPageAndSectionAndLang(String page, String section, String lang);
    
    List<ContentSection> findByPageAndLang(String page, String lang);
    
    List<ContentSection> findBySectionAndLang(String section, String lang);
    
    void deleteByPageAndLang(String page, String lang);
}