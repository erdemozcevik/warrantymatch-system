package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.EslesmeOnerisi;
import com.warrantymatch.api.repository.EslesmeOnerisiVeriDeposu;
import com.warrantymatch.api.service.EslesmeServisi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/matches")
public class EslesmeOnerisiController {

    private final EslesmeOnerisiVeriDeposu eslesmeOnerisiVeriDeposu;
    private final EslesmeServisi eslesmeServisi;

    public EslesmeOnerisiController(EslesmeOnerisiVeriDeposu eslesmeOnerisiVeriDeposu,
                                    EslesmeServisi eslesmeServisi) {
        this.eslesmeOnerisiVeriDeposu = eslesmeOnerisiVeriDeposu;
        this.eslesmeServisi = eslesmeServisi;
    }

    @GetMapping
    public List<EslesmeOnerisi> tumEslesmeOnerileriniGetir() {
        return eslesmeOnerisiVeriDeposu.findAll();
    }

    @PostMapping("/generate")
    public String eslesmeOnerileriOlustur() {
        eslesmeServisi.eslesmeOnerileriOlustur();
        return "Eşleşme önerileri oluşturuldu.";
    }
    @GetMapping("/generate-test")
    public String testIcinEslesmeOnerileriOlustur() {
        eslesmeServisi.eslesmeOnerileriOlustur();
        return "Eşleşme önerileri oluşturuldu.";
    }
}
