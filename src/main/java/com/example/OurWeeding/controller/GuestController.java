package com.example.OurWeeding.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OurWeeding.DTOs.*;
import com.example.OurWeeding.entity.Guest;
import com.example.OurWeeding.service.GuestService;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/guests")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GuestController {
    private final GuestService guestService;

    @GetMapping("/invitation/{token}")
    public ResponseEntity<Guest> getGuestByToken(@PathVariable String token) {
        return ResponseEntity.ok(guestService.getGuestByToken(token));
    }

    @PutMapping("/invitation/{token}/rsvp")
    public ResponseEntity<Guest> updateRsvp(
            @PathVariable String token,
            @Valid @RequestBody RsvpRequestDTO dto) {
        return ResponseEntity.ok(guestService.updateRsvp(token, dto));
    }

    @GetMapping("/wedding/{weddingId}")
    public ResponseEntity<List<Guest>> getGuestsByWedding(@PathVariable UUID weddingId) {
        return ResponseEntity.ok(guestService.getGuestsByWedding(weddingId));
    }

    @PostMapping("/wedding/{weddingId}")
    public ResponseEntity<Guest> createGuest(
            @PathVariable UUID weddingId,
            @Valid @RequestBody GuestDTO dto) {
        return ResponseEntity.ok(guestService.createGuest(weddingId, dto));
    }
}