package com.lavalliere.daniel.quarkus.web.rest;

import com.lavalliere.daniel.quarkus.data.entity.Service;
import com.lavalliere.daniel.quarkus.data.repository.ServiceRepository;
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
@Path("/rest/services")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServiceEndpoint {
    private final ServiceRepository serviceRepository;

    @GET
    public List<Service> getServices(@RestQuery("name") String name) {
        if (StringUtil.isNullOrEmpty(name)) {
            return serviceRepository.listAll();
        } else {
            return List.of(serviceRepository.findByName(name));
        }
    }

    @GET
    @Path("/{id}")
    public Service getService(@RestPath("id") long id) {
        Service service = serviceRepository.findById(id);
        if  (service == null) throw new WebApplicationException(HttpURLConnection.HTTP_NOT_FOUND);
        return service;
    }

    @POST
    @ResponseStatus(HttpURLConnection.HTTP_CREATED)
    @Transactional
    public Service addService(Service service) {
        serviceRepository.persist(service);
        return service;
    }

    @PUT
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void updateService(@RestPath("id")long id, Service service) {
        if (id != service.getId()) {
            throw new WebApplicationException(HttpURLConnection.HTTP_BAD_REQUEST);
        }

        Service entity = serviceRepository.findById(id);
        if  (entity == null) {
            throw new NotFoundException("Service with id " + id + " not found");
        }

        entity.setName(service.getName());
        entity.setPrice(service.getPrice());
        serviceRepository.persist(entity);
    }

    @DELETE
    @Path("/{id}")
    @ResponseStatus(HttpURLConnection.HTTP_NO_CONTENT)
    @Transactional
    public void deleteService(@RestPath("id") long id) {
        serviceRepository.deleteById(id);
    }
}
