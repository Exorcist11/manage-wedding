package com.example.OurWeeding.DTOs;

import lombok.*;
import jakarta.validation.constraints.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GuestGroupDTO {
    private UUID id;

    @NotBlank(message = "Tên nhóm không được để trống")
    private String groupName;

    private String description;

    private Long guestCount; // Số lượng khách trong nhóm
}