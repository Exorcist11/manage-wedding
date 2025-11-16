package com.example.OurWeeding.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.OurWeeding.entity.Guest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface GuestRepository extends JpaRepository<Guest, UUID> {
    List<Guest> findByWeddingId(UUID weddingId);

    Optional<Guest> findByInvitationToken(String token);

    List<Guest> findByWeddingIdAndGuestGroupId(UUID weddingId, UUID groupId);
}
