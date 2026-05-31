package com.warrantymatch.api.controller;

import com.warrantymatch.api.entity.IadeParca;
import com.warrantymatch.api.repository.IadeParcaVeriDeposu;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/parts")
public class IadeParcaController {

    private final IadeParcaVeriDeposu iadeParcaVeriDeposu;

    public IadeParcaController(IadeParcaVeriDeposu iadeParcaVeriDeposu) {
        this.iadeParcaVeriDeposu = iadeParcaVeriDeposu;
    }

    @GetMapping
    public List<IadeParca> tumParcalariGetir() {
        return iadeParcaVeriDeposu.findAll();
    }
}
