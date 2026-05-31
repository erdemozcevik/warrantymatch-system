package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.Musteri;
import com.warrantymatch.api.repository.MusteriVeriDeposu;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/customers")
public class MusteriController {
    private final MusteriVeriDeposu musteriVeriDeposu;

    public MusteriController(MusteriVeriDeposu musteriVeriDeposu) {
        this.musteriVeriDeposu = musteriVeriDeposu;
    }

    @GetMapping
    public List<Musteri> tumMusterileriGetir() {
        return musteriVeriDeposu.findAll();
    }
}
