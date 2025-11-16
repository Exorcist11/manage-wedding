package com.example.OurWeeding.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.OurWeeding.entity.Wedding;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WeddingRepository extends JpaRepository<Wedding, UUID> {
    Optional<Wedding> findBySlug(String slug);

    Optional<Wedding> findByIdAndUserId(UUID id, UUID userId);
}