package com.warrantymatch.api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "match_suggestions")
public class EslesmeOnerisi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "source_claim_id", nullable = false)
    private GarantiTalebi sourceClaim;

    @ManyToOne
    @JoinColumn(name = "donor_claim_id", nullable = false)
    private GarantiTalebi donorClaim;

    @Column(name = "match_status", length = 50)
    private String matchStatus;

    @Column(name = "note", length = 500)
    private String note;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
