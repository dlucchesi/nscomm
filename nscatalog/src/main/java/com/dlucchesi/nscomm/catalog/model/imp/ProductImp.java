package com.dlucchesi.nscomm.catalog.model.imp;

import com.dlucchesi.basic.model.imp.BasicEntityImp;
import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.Product;
import com.dlucchesi.nscomm.catalog.model.RelProductCatalog;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "t_product")
@SequenceGenerator(name="un_seq", sequenceName="t_product_seq", allocationSize=1)
public class ProductImp extends BasicEntityImp implements Product {

    @Column(nullable = false, length = 100)
    protected String name;
    @Column(length = 500)
    protected String description;
    @JsonIgnore
    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY,
            orphanRemoval = true,
            targetEntity = RelProductCatalogImp.class)
    protected Set<RelProductCatalog> prodCatalogsRels;

    public String toString() {
        return "ProductImp{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", " + super.toString() +
                '}';
    }
}
