package com.example.OurWeeding.DTOs;

import lombok.*;

import com.example.OurWeeding.entity.Guest;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RsvpRequestDTO {
    @NotNull(message = "Trạng thái RSVP không được để trống")
    private Guest.RsvpStatus rsvpStatus;

    @Min(value = 1, message = "Số khách tối thiểu là 1")
    private Integer numberOfGuests;

    private String note;
}
