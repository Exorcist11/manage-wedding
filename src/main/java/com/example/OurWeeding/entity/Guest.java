package com.example.OurWeeding.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "guests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Guest {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "wedding_id", nullable = false)
    private Wedding wedding;

    @ManyToOne
    @JoinColumn(name = "guest_group_id")
    private GuestGroup guestGroup;

    @Column(nullable = false)
    private String fullName;

    private String phone;
    private String email;

    @Column(unique = true, nullable = false)
    private String invitationToken;

    private String invitationUrl;

    @Enumerated(EnumType.STRING)
    private RsvpStatus rsvpStatus = RsvpStatus.PENDING;

    private Integer numberOfGuests = 1;

    @Column(columnDefinition = "TEXT")
    private String note;

    private LocalDateTime respondedAt;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum RsvpStatus {
        PENDING, ACCEPTED, DECLINED
    }
}