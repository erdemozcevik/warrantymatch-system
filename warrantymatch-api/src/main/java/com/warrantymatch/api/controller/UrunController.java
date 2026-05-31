package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.Urun;
import com.warrantymatch.api.repository.UrunVeriDeposu;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/products")
public class UrunController {
    private final UrunVeriDeposu urunVeriDeposu;

    public UrunController(UrunVeriDeposu urunVeriDeposu) {
        this.urunVeriDeposu = urunVeriDeposu;
    }

    @GetMapping
    public List<Urun> tumUrunleriGetir() {
        return urunVeriDeposu.findAll();
    }
}
