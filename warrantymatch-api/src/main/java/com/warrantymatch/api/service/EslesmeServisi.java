package com.warrantymatch.api.service;

import com.warrantymatch.api.entity.EslesmeOnerisi;
import com.warrantymatch.api.entity.GarantiTalebi;
import com.warrantymatch.api.entity.IadeParca;
import com.warrantymatch.api.repository.EslesmeOnerisiVeriDeposu;
import com.warrantymatch.api.repository.GarantiTalebiVeriDeposu;
import com.warrantymatch.api.repository.IadeParcaVeriDeposu;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EslesmeServisi {

    private final GarantiTalebiVeriDeposu garantiTalebiVeriDeposu;
    private final IadeParcaVeriDeposu iadeParcaVeriDeposu;
    private final EslesmeOnerisiVeriDeposu eslesmeOnerisiVeriDeposu;

    public EslesmeServisi(GarantiTalebiVeriDeposu garantiTalebiVeriDeposu,
                          IadeParcaVeriDeposu iadeParcaVeriDeposu,
                          EslesmeOnerisiVeriDeposu eslesmeOnerisiVeriDeposu) {
        this.garantiTalebiVeriDeposu = garantiTalebiVeriDeposu;
        this.iadeParcaVeriDeposu = iadeParcaVeriDeposu;
        this.eslesmeOnerisiVeriDeposu = eslesmeOnerisiVeriDeposu;
    }

    public void eslesmeOnerileriOlustur() {
        List<GarantiTalebi> garantiTalepleri = garantiTalebiVeriDeposu.findAll();

        for (GarantiTalebi kaynakTalep : garantiTalepleri) {
            for (GarantiTalebi vericiTalep : garantiTalepleri) {

                if (kaynakTalep.getId().equals(vericiTalep.getId())) {
                    continue;
                }

                boolean ayniModel = kaynakTalep.getSale().getProduct().getModelName()
                        .equals(vericiTalep.getSale().getProduct().getModelName());

                boolean ayniRenk = kaynakTalep.getSale().getProduct().getColor()
                        .equals(vericiTalep.getSale().getProduct().getColor());

                if (!ayniModel || !ayniRenk) {
                    continue;
                }

                boolean eslesebilirMi = tamamlayiciParcaVarMi(kaynakTalep, vericiTalep);

                if (eslesebilirMi) {
                    boolean zatenVarMi = eslesmeOnerisiVeriDeposu
                            .kaynakVeVericiTalebeGoreVarMi(kaynakTalep.getId(), vericiTalep.getId());

                    if (zatenVarMi) {
                        continue;
                    }

                    EslesmeOnerisi oneri = new EslesmeOnerisi();
                    oneri.setSourceClaim(kaynakTalep);
                    oneri.setDonorClaim(vericiTalep);
                    oneri.setMatchStatus("SUGGESTED");
                    oneri.setNote("Bu iki garanti kaydı aynı model ve renk üzerinde tamamlayıcı parçalara sahip.");

                    eslesmeOnerisiVeriDeposu.save(oneri);
                }
            }
        }
    }

    private boolean tamamlayiciParcaVarMi(GarantiTalebi kaynakTalep, GarantiTalebi vericiTalep) {
        List<IadeParca> kaynakParcalar =
                iadeParcaVeriDeposu.garantiTalebineGoreParcalariBul(kaynakTalep.getId());

        List<IadeParca> vericiParcalar =
                iadeParcaVeriDeposu.garantiTalebineGoreParcalariBul(vericiTalep.getId());

        for (IadeParca kaynakParca : kaynakParcalar) {

            boolean kaynakParcaBozukMu = !kaynakParca.getConditionStatus().equals("USABLE");

            if (kaynakParcaBozukMu) {
                boolean vericideKullanilabilirAyniParcaVarMi = vericiParcalar.stream()
                        .anyMatch(vericiParca ->
                                vericiParca.getPartType().equals(kaynakParca.getPartType())
                                        && vericiParca.getConditionStatus().equals("USABLE")
                        );

                if (vericideKullanilabilirAyniParcaVarMi) {
                    return true;
                }
            }
        }

        return false;
    }
}
