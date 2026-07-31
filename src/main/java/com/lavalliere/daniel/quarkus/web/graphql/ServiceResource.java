package com.lavalliere.daniel.quarkus.web.graphql;

import com.lavalliere.daniel.quarkus.data.entity.Service;
import com.lavalliere.daniel.quarkus.services.ServiceService;
import com.lavalliere.daniel.quarkus.web.graphql.input.ServiceInput;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.graphql.*;

import java.util.List;

@RequiredArgsConstructor
@GraphQLApi
public class ServiceResource {
    private final ServiceService service;

    @Query("allServices")
    @Description("Get all services available in the system")
    public List<Service> getAllServices() {
        return service.getAllServices();
    }

    @Mutation("addService")
    @Description("Add a service to the system")
    public Service addService(ServiceInput input) {
        return service.addService(input.getEntity());
    }

    @Query("getService")
    @Description("Gets an individual service by ID")
    public Service getService(@Name("id")long id){
        return service.getService(id);
    }

    @Mutation("updateService")
    @Description("Updates an individual service")
    public Service updateService(Service updatedService){
        return service.updateService(updatedService);
    }

    @Mutation("deleteService")
    @Description("Deletes an individual service")
    public Service deleteService(@Name("id")long id){
        Service deletedService = service.getService(id);
        service.deleteService(id);
        return deletedService;
    }

}
