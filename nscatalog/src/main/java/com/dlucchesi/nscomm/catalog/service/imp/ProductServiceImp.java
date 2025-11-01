package com.dlucchesi.nscomm.catalog.service.imp;

import com.dlucchesi.nscomm.catalog.model.imp.ProductImp;
import com.dlucchesi.nscomm.catalog.repository.ProductImpRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service("productService")
@Slf4j
@Qualifier("defaultProductService")
@RequiredArgsConstructor
public class ProductServiceImp {

    protected final ProductImpRepository repository;

    public ProductImp save(ProductImp product) {
        return repository.save(product);
    }

    public ProductImp findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Set<ProductImp> findByName(String name) {
        return repository.fndByNameAndIsDeleted(name, false);
    }
}
