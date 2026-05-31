package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.GarantiTalebi;
import com.warrantymatch.api.repository.GarantiTalebiVeriDeposu;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/claims")
public class GarantiTalebiController {

    private final GarantiTalebiVeriDeposu garantiTalebiVeriDeposu;

    public GarantiTalebiController(GarantiTalebiVeriDeposu garantiTalebiVeriDeposu) {
        this.garantiTalebiVeriDeposu = garantiTalebiVeriDeposu;
    }

    @GetMapping
    public List<GarantiTalebi> tumGarantiTalepleriniGetir() {
        return garantiTalebiVeriDeposu.findAll();
    }
}
