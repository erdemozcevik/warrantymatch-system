package com.warrantymatch.api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "returned_item_parts")
public class IadeParca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "claim_id", nullable = false)
    private GarantiTalebi warrantyClaim;

    @Column(name = "part_type", nullable = false, length = 50)
    private String partType;

    @Column(name = "condition_status", nullable = false, length = 50)
    private String conditionStatus;

    @Column(name = "note", length = 300)
    private String note;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
