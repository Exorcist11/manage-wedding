package com.example.OurWeeding.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.OurWeeding.entity.GuestbookEntry;

import java.util.List;
import java.util.UUID;

@Repository
public interface GuestbookEntryRepository extends JpaRepository<GuestbookEntry, UUID> {
    List<GuestbookEntry> findByWeddingIdAndIsApprovedTrue(UUID weddingId);
}
