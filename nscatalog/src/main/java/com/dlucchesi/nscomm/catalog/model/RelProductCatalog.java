package com.dlucchesi.nscomm.catalog.model;

import com.dlucchesi.basic.model.BasicEntity;

public interface RelProductCatalog extends BasicEntity {

    Catalog getCatalog();

    Product getProduct();

    void setCatalog(Catalog catalog);

    void setProduct(Product product);
}
