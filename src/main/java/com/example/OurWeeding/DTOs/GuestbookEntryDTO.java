package com.example.OurWeeding.DTOs;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuestbookEntryDTO {
    @NotBlank(message = "Tên không được để trống")
    private String guestName;

    @NotBlank(message = "Lời nhắn không được để trống")
    @Size(max = 500, message = "Lời nhắn không quá 500 ký tự")
    private String message;
}