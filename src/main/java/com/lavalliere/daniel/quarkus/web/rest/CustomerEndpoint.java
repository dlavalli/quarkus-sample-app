package com.lavalliere.daniel.quarkus.web.rest;

import com.lavalliere.daniel.quarkus.data.entity.Customer;
import com.lavalliere.daniel.quarkus.data.repository.CustomerRepository;
import io.quarkus.runtime.util.StringUtil;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import org.jboss.resteasy.reactive.ResponseStatus;
import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;
import java.net.HttpURLConnection;

import java.util.List;

@RequiredArgsConstructor
@Path("/rest/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerEndpoint {
    private final CustomerRepository customerRepository;

    @GET
    public List<Customer> getCustomers(@RestQuery("email") String email) {
        if (StringUtil.isNullOrEmpty(email)) {
            return customerRepository.listAll();
        } else {
            return List.of(customerRepository.findByEmail(email));
        }
    }

    @GET
    @Path("/{id}")
    public Customer getCustomer(@RestPath("id") long id) {
        Customer customer = customerRepository.findById(id);
        if  (customer == null) throw new WebApplicationException(HttpURLConnection.HTTP_NOT_FOUND);
        return customer;
    }

    @POST
    @ResponseStatus(HttpURLConnection.HTTP_CREATED)
    @Transactional
    public Customer addCustomer(Customer customer) {
        customerRepository.persist(customer);
        return customer;
    }

    @PUT
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void updateCustomer(@RestPath("id")long id, Customer customer) {
        if (id != customer.getId()) {
            throw new WebApplicationException(HttpURLConnection.HTTP_BAD_REQUEST);
        }

        Customer entity = customerRepository.findById(id);
        if  (entity == null) {
            throw new NotFoundException("Customer with id " + id + " not found");
        }

        entity.setAddress(customer.getAddress());
        entity.setEmail(customer.getEmail());
        entity.setFirstName(customer.getFirstName());
        entity.setLastName(customer.getLastName());
        entity.setPhone(customer.getPhone());
        customerRepository.persist(entity);
    }

    @DELETE
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void deleteCustomer(@RestPath("id") long id) {
        customerRepository.deleteById(id);
    }
}
