package com.dlucchesi.nscomm.catalog.service.imp;

import com.dlucchesi.basic.util.BasicEntityUtil;
import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;
import com.dlucchesi.nscomm.catalog.repository.CatalogImpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service("catalogService")
@Qualifier("defaultCatalogService")
@RequiredArgsConstructor
public class CatalogServiceImp {

    protected final CatalogImpRepository repository;

    public Set<Catalog> findByLabel(String label) {
        return repository.findByLabelNotDeleted(label).stream().map(c -> (Catalog) c).collect(Collectors.toSet());
    }

    public Catalog save(Catalog catalog) {
        return repository.save((CatalogImp) catalog);
    }

    public Boolean delete(Long id) {
        Catalog entity = repository.findById(id).orElseThrow();
        BasicEntityUtil.deleteEntity(entity);
        save((CatalogImp) entity);
        return entity.getIsDeleted();
    }

}
