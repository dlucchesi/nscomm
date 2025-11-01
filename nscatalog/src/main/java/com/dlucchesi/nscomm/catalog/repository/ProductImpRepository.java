package com.dlucchesi.nscomm.catalog.repository;

import com.dlucchesi.basic.repository.BasicEntityImpRepository;
import com.dlucchesi.nscomm.catalog.model.imp.ProductImp;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ProductImpRepository extends BasicEntityImpRepository<ProductImp> {

    Set<ProductImp> fndByName(String name);
    Set<ProductImp> fndByNameAndIsDeleted(String name, Boolean isDeleted);
    Set<ProductImp> fndByNameAndIsActive(String name, Boolean isActive);
}
