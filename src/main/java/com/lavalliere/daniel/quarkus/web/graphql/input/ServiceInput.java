package com.lavalliere.daniel.quarkus.web.graphql.input;

import com.lavalliere.daniel.quarkus.data.entity.Service;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceInput {
    // @Column(name="name")
    private String name;

    // @Column(name="price")
    private BigDecimal price;

    public Service getEntity() {
        return Service.builder()
            .name(name)
            .price(price)
            .build();
    }

    @Override
    public String toString() {
        return "Service{" +
            "name='" + name + '\'' +
            ", price=" + price +
            '}';
    }
}
