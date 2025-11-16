package com.example.OurWeeding.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OurWeeding.DTOs.GuestbookEntryDTO;
import com.example.OurWeeding.entity.GuestbookEntry;
import com.example.OurWeeding.service.GuestbookService;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/guestbook")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GuestbookController {
    private final GuestbookService guestbookService;

    @GetMapping("/wedding/{weddingId}")
    public ResponseEntity<List<GuestbookEntry>> getEntries(@PathVariable UUID weddingId) {
        return ResponseEntity.ok(guestbookService.getApprovedEntries(weddingId));
    }

    @PostMapping("/wedding/{weddingId}")
    public ResponseEntity<GuestbookEntry> addEntry(
            @PathVariable UUID weddingId,
            @RequestHeader(value = "X-Guest-Token", required = false) String guestToken,
            @Valid @RequestBody GuestbookEntryDTO dto) {
        return ResponseEntity.ok(guestbookService.addEntry(weddingId, guestToken, dto));
    }
}