package com.warrantymatch.api.repository;

import com.warrantymatch.api.entity.Urun;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UrunVeriDeposu extends JpaRepository<Urun, Integer>
{

}
