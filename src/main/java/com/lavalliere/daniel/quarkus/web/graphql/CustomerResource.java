package com.lavalliere.daniel.quarkus.web.graphql;

import com.lavalliere.daniel.quarkus.data.entity.Customer;
import com.lavalliere.daniel.quarkus.services.CustomerService;
import com.lavalliere.daniel.quarkus.web.graphql.input.CustomerInput;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.graphql.*;

import java.util.List;

@RequiredArgsConstructor
@GraphQLApi
public class CustomerResource {
    private final CustomerService service;

    @Query("allCustomers")
    @Description("Get all customers available in the system")
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @Mutation("addCustomer")
    @Description("Add a customer to the system")
    public Customer addCustomer(CustomerInput input) {
        return service.addCustomer(input.getEntity());
    }

    @Query("getCustomer")
    @Description("Gets an individual customer by ID")
    public Customer getCustomer(@Name("id")long id){
        return service.getCustomer(id);
    }

    @Mutation("updateCustomer")
    @Description("Updates an individual customer")
    public Customer updateCustomer(Customer updatedCustomer){
        return service.updateCustomer(updatedCustomer);
    }

    @Mutation("deleteCustomer")
    @Description("Deletes an individual customer")
    public Customer deleteCustomer(@Name("id")long id){
        Customer deletedCustomer = service.getCustomer(id);
        service.deleteCustomer(id);
        return deletedCustomer;
    }
}
