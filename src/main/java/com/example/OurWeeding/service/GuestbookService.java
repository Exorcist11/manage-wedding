package com.example.OurWeeding.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OurWeeding.DTOs.*;
import com.example.OurWeeding.entity.*;
import com.example.OurWeeding.repository.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class GuestbookService {
    private final GuestbookEntryRepository guestbookRepository;
    private final WeddingRepository weddingRepository;
    private final GuestRepository guestRepository;

    @Transactional
    public GuestbookEntry addEntry(UUID weddingId, String guestToken, GuestbookEntryDTO dto) {
        Wedding wedding = weddingRepository.findById(weddingId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đám cưới"));

        Guest guest = guestRepository.findByInvitationToken(guestToken).orElse(null);

        GuestbookEntry entry = GuestbookEntry.builder()
                .wedding(wedding)
                .guest(guest)
                .guestName(dto.getGuestName())
                .message(dto.getMessage())
                .build();

        return guestbookRepository.save(entry);
    }

    public List<GuestbookEntry> getApprovedEntries(UUID weddingId) {
        return guestbookRepository.findByWeddingIdAndIsApprovedTrue(weddingId);
    }
}