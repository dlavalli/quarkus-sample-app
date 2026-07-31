package com.lavalliere.daniel.quarkus.web.graphql.input;

import com.lavalliere.daniel.quarkus.data.entity.Vendor;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VendorInput {

    private String name;
    private String contact;
    private String phone;
    private String email;
    private String address;

    public Vendor getEntity() {
        return Vendor.builder()
            .name(name)
            .contact(contact)
            .phone(phone)
            .email(email)
            .address(address)
            .build();
    }

    @Override
    public String toString() {
        return "Vendor{" +
            "name='" + name + '\'' +
            ", contact='" + contact + '\'' +
            ", phone='" + phone + '\'' +
            ", email='" + email + '\'' +
            ", address='" + address + '\'' +
            '}';
    }

}
