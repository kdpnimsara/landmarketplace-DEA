package com.example.landmarketplace.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "lands")
@Data
public class Land {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    @Positive(message = "Perch price must be greater than zero")
    private Double perchPrice;

    private String landType;

    @Positive(message = "Size must be greater than zero")
    private Double size;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String imageUrl;

    @NotBlank(message = "Contact number is required")
    @Pattern(regexp = "0\\d{9}", message = "Enter a valid 10-digit Sri Lankan mobile number (e.g. 0771234567)")
    private String contactNumber;

    private String status;
    private String postedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    @JsonIgnore
    private User owner;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = "AVAILABLE";
        }
    }
}













