package com.warrantymatch.api.repository;

import com.warrantymatch.api.entity.EslesmeOnerisi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EslesmeOnerisiVeriDeposu extends JpaRepository<EslesmeOnerisi, Integer> {

    @Query("""
            select count(eslesme) > 0
            from EslesmeOnerisi eslesme
            where eslesme.sourceClaim.id = :kaynakTalepId
              and eslesme.donorClaim.id = :vericiTalepId
            """)
    boolean kaynakVeVericiTalebeGoreVarMi(@Param("kaynakTalepId") Integer kaynakTalepId,
                                          @Param("vericiTalepId") Integer vericiTalepId);
}
