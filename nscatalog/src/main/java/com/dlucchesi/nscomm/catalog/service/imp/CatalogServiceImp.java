package com.dlucchesi.nscomm.catalog.service.imp;

import com.dlucchesi.basic.util.BasicEntityUtil;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;
import com.dlucchesi.nscomm.catalog.repository.CatalogImpRepository;
import com.dlucchesi.nscomm.catalog.service.CatalogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service("catalogService")
@Slf4j
@Qualifier("defaultCatalogService")
@RequiredArgsConstructor
public class CatalogServiceImp implements CatalogService {

    protected final CatalogImpRepository repository;

    @Override
    public CatalogImp findByLabelAndVersion(String label, Long version){
        return repository.findByLabelAndVersion(label,version);
    }

    @Override
    public Set<CatalogImp> findByLabel(String label) {
        return repository.findByLabelAndIsDeleted(label, false);
    }

    @Override
    public CatalogImp save(CatalogImp catalog) {
        return repository.save(catalog);
    }

    @Override
    public Boolean delete(Long id) {
        CatalogImp entity = repository.findById(id).orElseThrow();
        BasicEntityUtil.deleteEntity(entity);
        save(entity);
        return entity.getIsDeleted();
    }

}
