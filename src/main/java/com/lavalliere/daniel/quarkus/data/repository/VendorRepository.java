package com.lavalliere.daniel.quarkus.data.repository;

import com.lavalliere.daniel.quarkus.data.entity.Vendor;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VendorRepository implements PanacheRepository<Vendor> {
    public Vendor findByEmail(String email) {
        return find("email", email).firstResult();
    }

    public Vendor findByName(String name) {
        // find("name ILIKE ?1", "%" + term + "%").list();
        return find("lower(name) = lower(?1)", name).firstResult();
    }
}
