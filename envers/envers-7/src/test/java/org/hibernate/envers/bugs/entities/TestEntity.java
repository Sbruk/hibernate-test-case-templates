package org.hibernate.envers.bugs.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.envers.Audited;

@Entity
@Table(name = "dummy_table", schema = "different_schema")
@Audited
public class TestEntity {
    private Integer id;

    @Id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
