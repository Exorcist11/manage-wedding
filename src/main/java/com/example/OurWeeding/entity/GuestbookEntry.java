package com.example.OurWeeding.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "guestbook_entries")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GuestbookEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "wedding_id", nullable = false)
    private Wedding wedding;

    @ManyToOne
    @JoinColumn(name = "guest_id")
    private Guest guest;

    @Column(nullable = false)
    private String guestName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    private Boolean isApproved = true;

    @CreationTimestamp
    private LocalDateTime createdAt;
}