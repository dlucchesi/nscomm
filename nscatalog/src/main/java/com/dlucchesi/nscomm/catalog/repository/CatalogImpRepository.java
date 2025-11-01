package com.dlucchesi.nscomm.catalog.repository;

import com.dlucchesi.basic.repository.BasicEntityImpRepository;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface CatalogImpRepository extends BasicEntityImpRepository<CatalogImp> {

    Set<CatalogImp> findByLabel(String label);
    Set<CatalogImp> findByLabelAndIsDeleted(String label, Boolean isDeleted);
    CatalogImp findByLabelAndVersion(String label, Long version);
}
