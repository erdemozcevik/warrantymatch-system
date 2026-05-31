package com.warrantymatch.api.repository;

import com.warrantymatch.api.entity.IadeParca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IadeParcaVeriDeposu extends JpaRepository<IadeParca, Integer> {

    @Query("""
            select parca
            from IadeParca parca
            where parca.warrantyClaim.id = :garantiTalepId
            """)
    List<IadeParca> garantiTalebineGoreParcalariBul(@Param("garantiTalepId") Integer garantiTalepId);
}
