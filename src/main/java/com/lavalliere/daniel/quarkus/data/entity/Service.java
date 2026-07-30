package com.lavalliere.daniel.quarkus.data.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name="services")
public class Service {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="service_id")
    private long id;

    // @Column(name="name")
    private String name;

    // @Column(name="price")
    private BigDecimal price;

    @Override
    public String toString() {
        return "Service{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", price=" + price +
            '}';
    }
}
