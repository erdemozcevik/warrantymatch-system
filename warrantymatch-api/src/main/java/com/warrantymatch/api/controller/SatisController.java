package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.Satis;
import com.warrantymatch.api.repository.SatisVeriDeposu;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/sales")
public class SatisController {

    private final SatisVeriDeposu satisVeriDeposu;

    public SatisController(SatisVeriDeposu satisVeriDeposu) {
        this.satisVeriDeposu = satisVeriDeposu;
    }

    @GetMapping
    public List<Satis> tumSatislariGetir() {
        return satisVeriDeposu.findAll();
    }
}
