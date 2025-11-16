package com.example.OurWeeding.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "guest_groups")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GuestGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "wedding_id", nullable = false)
    private Wedding wedding;

    @Column(nullable = false)
    private String groupName;

    private String description;

    @CreationTimestamp
    private LocalDateTime createdAt;
}