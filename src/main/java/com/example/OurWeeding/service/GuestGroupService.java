package com.example.OurWeeding.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OurWeeding.DTOs.GuestGroupDTO;
import com.example.OurWeeding.entity.*;
import com.example.OurWeeding.repository.*;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GuestGroupService {
    private final GuestGroupRepository guestGroupRepository;
    private final WeddingRepository weddingRepository;
    private final GuestRepository guestRepository;

    @Transactional
    public GuestGroup createGuestGroup(UUID weddingId, GuestGroupDTO dto) {
        Wedding wedding = weddingRepository.findById(weddingId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đám cưới"));

        GuestGroup guestGroup = GuestGroup.builder()
                .wedding(wedding)
                .groupName(dto.getGroupName())
                .description(dto.getDescription())
                .build();

        return guestGroupRepository.save(guestGroup);
    }

    public List<GuestGroupDTO> getGroupsByWedding(UUID weddingId) {
        List<GuestGroup> groups = guestGroupRepository.findByWeddingId(weddingId);

        // Đếm số khách trong mỗi nhóm
        return groups.stream().map(group -> {
            long count = guestRepository.findByWeddingIdAndGuestGroupId(
                    weddingId, group.getId()).size();

            return GuestGroupDTO.builder()
                    .id(group.getId())
                    .groupName(group.getGroupName())
                    .description(group.getDescription())
                    .guestCount(count)
                    .build();
        }).collect(Collectors.toList());
    }

    public GuestGroup getGroupById(UUID groupId) {
        return guestGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhóm khách mời"));
    }

    @Transactional
    public GuestGroup updateGuestGroup(UUID groupId, GuestGroupDTO dto) {
        GuestGroup group = getGroupById(groupId);
        group.setGroupName(dto.getGroupName());
        group.setDescription(dto.getDescription());
        return guestGroupRepository.save(group);
    }

    @Transactional
    public void deleteGuestGroup(UUID groupId) {
        GuestGroup group = getGroupById(groupId);

        // Kiểm tra xem nhóm có khách không
        List<Guest> guests = guestRepository.findByWeddingIdAndGuestGroupId(
                group.getWedding().getId(), groupId);

        if (!guests.isEmpty()) {
            // Set guest_group_id = null cho các khách trong nhóm
            guests.forEach(guest -> {
                guest.setGuestGroup(null);
                guestRepository.save(guest);
            });
        }

        guestGroupRepository.delete(group);
    }

    // Lấy danh sách khách không thuộc nhóm nào
    public List<Guest> getGuestsWithoutGroup(UUID weddingId) {
        return guestRepository.findByWeddingId(weddingId).stream()
                .filter(guest -> guest.getGuestGroup() == null)
                .collect(Collectors.toList());
    }
}