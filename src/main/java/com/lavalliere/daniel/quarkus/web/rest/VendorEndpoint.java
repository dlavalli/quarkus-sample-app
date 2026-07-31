package com.lavalliere.daniel.quarkus.web.rest;

import com.lavalliere.daniel.quarkus.data.entity.Vendor;
import com.lavalliere.daniel.quarkus.data.repository.VendorRepository;
import io.quarkus.runtime.util.StringUtil;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import org.jboss.resteasy.reactive.ResponseStatus;
import org.jboss.resteasy.reactive.RestPath;
import org.jboss.resteasy.reactive.RestQuery;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Path("/rest/vendors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VendorEndpoint {
    private final VendorRepository vendorRepository;

    @GET
    public List<Vendor> getVendors(@RestQuery("name") String name, @RestQuery("email") String email) {
        if(StringUtil.isNullOrEmpty(email) && StringUtil.isNullOrEmpty(name)){
            return this.vendorRepository.listAll();
        }else{
            List<Vendor> vendors = new ArrayList<>();
            if(!StringUtil.isNullOrEmpty(email) && !StringUtil.isNullOrEmpty(name)){
                Vendor vendor = this.vendorRepository.findByNameAndEmail(name, email);
                vendors.add(vendor);
            }else if(!StringUtil.isNullOrEmpty(email)){
                Vendor vendor = this.vendorRepository.findByEmail(email);
                vendors.add(vendor);
            }else{
                Vendor vendor = this.vendorRepository.findByName(name);
                vendors.add(vendor);
            }
            return vendors;
        }
    }

    @GET
    @Path("/{id}")
    public Vendor getVendor(@RestPath("id") long id) {
        Vendor vendor = vendorRepository.findById(id);
        if  (vendor == null) throw new WebApplicationException(HttpURLConnection.HTTP_NOT_FOUND);
        return vendor;
    }

    @POST
    @ResponseStatus(HttpURLConnection.HTTP_CREATED)
    @Transactional
    public Vendor addVendor(Vendor vendor) {
        vendorRepository.persist(vendor);
        return vendor;
    }

    @PUT
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void updateVendor(@RestPath("id")long id, Vendor vendor) {
        if (id != vendor.getId()) {
            throw new WebApplicationException(HttpURLConnection.HTTP_BAD_REQUEST);
        }

        Vendor entity = vendorRepository.findById(id);
        if  (entity == null) {
            throw new NotFoundException("Customer with id " + id + " not found");
        }

        entity.setName(vendor.getName());
        entity.setContact(vendor.getContact());
        entity.setAddress(vendor.getAddress());
        entity.setEmail(vendor.getEmail());
        entity.setPhone(vendor.getPhone());
        vendorRepository.persist(entity);
    }

    @DELETE
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void deleteVendor(@RestPath("id") long id) {
        vendorRepository.deleteById(id);
    }
}
