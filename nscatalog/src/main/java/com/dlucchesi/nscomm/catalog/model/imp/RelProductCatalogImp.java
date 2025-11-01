package com.dlucchesi.nscomm.catalog.model.imp;

import com.dlucchesi.basic.model.imp.BasicEntityImp;
import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.Product;
import com.dlucchesi.nscomm.catalog.model.RelProductCatalog;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "t_catalog_products", uniqueConstraints = @UniqueConstraint(name = "uk_t_catalog_products", columnNames = {"product", "catalog"}))
@SequenceGenerator(name="un_seq", sequenceName="t_cat_prod_seq", allocationSize=1)
public class RelProductCatalogImp extends BasicEntityImp implements RelProductCatalog {

    protected Catalog catalog;
    @ManyToOne(fetch = FetchType.LAZY, targetEntity = ProductImp.class)
    protected Product product;

    public String toString() {
        return "RelProductCatalogImp{" +
                "catalogId=" + catalog.getId() +
                ", productId=" + product.getId() +
                ", " + super.toString() +
                '}';
    }

}
