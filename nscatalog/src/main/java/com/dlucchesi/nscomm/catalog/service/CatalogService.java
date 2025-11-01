package com.dlucchesi.nscomm.catalog.service;

import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;

import java.util.Set;

public interface CatalogService {

    CatalogImp findByLabelAndVersion(String label, Long version);

    Set<CatalogImp> findByLabel(String label);

    CatalogImp save(CatalogImp catalog);

    Boolean delete(Long id);
}
