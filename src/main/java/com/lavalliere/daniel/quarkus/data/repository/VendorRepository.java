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

    public Vendor findByNameAndEmail(String name, String email) {
        // Alternate way of doing this BUT Parameters.with is deprecated

        // return find("lower(name) = :name and email = :email ",
        //             Parameters.with("name", name.toLowerCase()).and("email",email)).firstResult();
        return find("lower(name) = lower(?1) and lower(email) = lower(?2)", name, email).firstResult();
    }
}
