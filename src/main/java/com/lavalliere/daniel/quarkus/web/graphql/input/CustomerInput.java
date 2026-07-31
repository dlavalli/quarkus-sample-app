package com.lavalliere.daniel.quarkus.web.graphql.input;

import com.lavalliere.daniel.quarkus.data.entity.Customer;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerInput {
    private String firstName;
    private String lastName;

    private String email;
    private String phone;
    private String address;

    public Customer getEntity() {
        return Customer.builder()
            .firstName(firstName)
            .lastName(lastName)
            .email(email)
            .phone(phone)
            .address(address)
            .build();

    }

    @Override
    public String toString() {
        return "Customer{" +
            "firstName='" + firstName + '\'' +
            ", lastName='" + lastName + '\'' +
            ", email='" + email + '\'' +
            ", phone='" + phone + '\'' +
            ", address='" + address + '\'' +
            '}';
    }
}
