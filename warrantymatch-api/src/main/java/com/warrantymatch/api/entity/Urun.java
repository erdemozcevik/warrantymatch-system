package com.warrantymatch.api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "products")
public class Urun {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "model_name", nullable = false, length = 100)
    private String modelName;

    @Column(name = "color", nullable = false, length = 50)
    private String color;

    @Column(name = "serial_number", nullable = false, unique = true, length = 100)
    private String serialNumber;

    @Column(name = "frame_type", length = 50)
    private String frameType;

    @Column(name = "lens_type", length = 50)
    private String lensType;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
