package com.lavalliere.daniel.quarkus.data.repository;

import com.lavalliere.daniel.quarkus.data.entity.Customer;
import com.lavalliere.daniel.quarkus.data.entity.Service;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

import java.util.List;


@ApplicationScoped
// public class ServiceRepository {
public class ServiceRepository implements PanacheRepository<Service> {
    public Service findByName(String name){
        return find("name", name).firstResult();
    }
//    Version of the repository without Panache
//    private final EntityManager em;
//
//    public ServiceRepository(EntityManager em) {
//        this.em = em;
//    }
//
//    // The tedious way to implement a repository using native queries without using Panache
//    public List<Service> getAllServices() {
//        return em.createQuery("select s from Service s ", Service.class).getResultList();
//    }
}
