package com.example.OurWeeding.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.OurWeeding.entity.GuestGroup;

import java.util.List;
import java.util.UUID;

@Repository
public interface GuestGroupRepository extends JpaRepository<GuestGroup, UUID> {
    List<GuestGroup> findByWeddingId(UUID weddingId);
}