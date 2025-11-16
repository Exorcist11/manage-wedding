package com.example.OurWeeding.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OurWeeding.DTOs.*;
import com.example.OurWeeding.entity.*;
import com.example.OurWeeding.repository.*;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class GuestService {
    private final GuestRepository guestRepository;
    private final WeddingRepository weddingRepository;
    private final GuestGroupRepository guestGroupRepository;

    @Transactional
    public Guest createGuest(UUID weddingId, GuestDTO dto) {
        Wedding wedding = weddingRepository.findById(weddingId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đám cưới"));

        GuestGroup group = null;
        if (dto.getGuestGroupId() != null) {
            group = guestGroupRepository.findById(dto.getGuestGroupId())
                    .orElse(null);
        }

        String token = UUID.randomUUID().toString().replace("-", "");

        Guest guest = Guest.builder()
                .wedding(wedding)
                .guestGroup(group)
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .invitationToken(token)
                .invitationUrl("https://yourdomain.com/invitation/" + token)
                .build();

        return guestRepository.save(guest);
    }

    public List<Guest> getGuestsByWedding(UUID weddingId) {
        return guestRepository.findByWeddingId(weddingId);
    }

    public Guest getGuestByToken(String token) {
        return guestRepository.findByInvitationToken(token)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thiệp mời"));
    }

    @Transactional
    public Guest updateRsvp(String token, RsvpRequestDTO dto) {
        Guest guest = getGuestByToken(token);
        guest.setRsvpStatus(dto.getRsvpStatus());
        guest.setNumberOfGuests(dto.getNumberOfGuests());
        guest.setNote(dto.getNote());
        guest.setRespondedAt(LocalDateTime.now());
        return guestRepository.save(guest);
    }
}
