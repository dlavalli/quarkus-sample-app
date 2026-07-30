package com.lavalliere.daniel.quarkus.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="vendors")
public class Vendor {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="vendor_id")
    private long id;

    private String name;
    private String contact;
    private String phone;
    private String email;
    private String address;

    @Override
    public String toString() {
        return "Vendor{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", contact='" + contact + '\'' +
            ", phone='" + phone + '\'' +
            ", email='" + email + '\'' +
            ", address='" + address + '\'' +
            '}';
    }
}
