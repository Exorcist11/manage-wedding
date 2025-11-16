package com.example.OurWeeding.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OurWeeding.DTOs.*;
import com.example.OurWeeding.entity.*;
import com.example.OurWeeding.service.*;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/guest-groups")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GuestGroupController {
    private final GuestGroupService guestGroupService;

    // Tạo nhóm khách mời mới
    @PostMapping("/wedding/{weddingId}")
    public ResponseEntity<GuestGroup> createGuestGroup(
            @PathVariable UUID weddingId,
            @Valid @RequestBody GuestGroupDTO dto) {
        return ResponseEntity.ok(guestGroupService.createGuestGroup(weddingId, dto));
    }

    // Lấy danh sách nhóm theo wedding (kèm số lượng khách)
    @GetMapping("/wedding/{weddingId}")
    public ResponseEntity<List<GuestGroupDTO>> getGroupsByWedding(
            @PathVariable UUID weddingId) {
        return ResponseEntity.ok(guestGroupService.getGroupsByWedding(weddingId));
    }

    // Lấy thông tin chi tiết 1 nhóm
    @GetMapping("/{groupId}")
    public ResponseEntity<GuestGroup> getGroupById(@PathVariable UUID groupId) {
        return ResponseEntity.ok(guestGroupService.getGroupById(groupId));
    }

    // Cập nhật thông tin nhóm
    @PutMapping("/{groupId}")
    public ResponseEntity<GuestGroup> updateGuestGroup(
            @PathVariable UUID groupId,
            @Valid @RequestBody GuestGroupDTO dto) {
        return ResponseEntity.ok(guestGroupService.updateGuestGroup(groupId, dto));
    }

    // Xóa nhóm (các khách trong nhóm sẽ không thuộc nhóm nào)
    @DeleteMapping("/{groupId}")
    public ResponseEntity<Void> deleteGuestGroup(@PathVariable UUID groupId) {
        guestGroupService.deleteGuestGroup(groupId);
        return ResponseEntity.noContent().build();
    }

    // Lấy danh sách khách không thuộc nhóm nào
    @GetMapping("/wedding/{weddingId}/ungrouped-guests")
    public ResponseEntity<List<Guest>> getGuestsWithoutGroup(
            @PathVariable UUID weddingId) {
        return ResponseEntity.ok(guestGroupService.getGuestsWithoutGroup(weddingId));
    }
}