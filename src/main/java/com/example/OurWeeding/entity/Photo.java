package com.example.OurWeeding.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "photos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Photo {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "wedding_id", nullable = false)
    private Wedding wedding;

    @Column(nullable = false)
    private String url;

    private String thumbnailUrl;
    private String caption;
    private Integer orderIndex = 0;
    private Boolean isCover = false;

    @CreationTimestamp
    private LocalDateTime uploadedAt;
}
