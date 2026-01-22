package fr.osmause.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.osmause.model.ImageConfig;

import java.util.Optional;

@Repository
public interface ImageConfigRepository extends JpaRepository<ImageConfig, Long> {
    Optional<ImageConfig> findByImageName(String imageName);
}