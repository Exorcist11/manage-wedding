package com.example.OurWeeding.DTOs;

import lombok.*;
import jakarta.validation.constraints.*;
import java.util.UUID;

import com.example.OurWeeding.entity.Guest;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GuestDTO {
    private UUID id;

    @NotBlank(message = "Tên không được để trống")
    private String fullName;

    private String phone;

    @Email(message = "Email không hợp lệ")
    private String email;

    private UUID guestGroupId;
    private String invitationUrl;
    private Guest.RsvpStatus rsvpStatus;
    private Integer numberOfGuests;
    private String note;
}