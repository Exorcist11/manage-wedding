package com.example.OurWeeding.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "weddings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wedding {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String groomName;

    @Column(nullable = false)
    private String brideName;

    @Column(nullable = false)
    private LocalDate weddingDate;

    private LocalTime weddingTime;

    private String venueName;
    private String venueAddress;
    private String venueMapUrl;

    @Column(unique = true, nullable = false)
    private String slug;

    private String themeColor = "#ff69b4";

    @Column(columnDefinition = "TEXT")
    private String customCss;

    private Boolean isPublished = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}