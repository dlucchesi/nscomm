package com.dlucchesi.nscomm.catalog.model.imp;

import com.dlucchesi.basic.model.imp.BasicEntityImp;
import com.dlucchesi.nscomm.catalog.model.Catalog;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "t_catalog")
public class CatalogImp extends BasicEntityImp implements Catalog {

    @Column(nullable = false, length = 100)
    protected String label;
    protected String description;
    @Column(nullable = false)
    protected Long version;

}
