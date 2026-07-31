package com.lavalliere.daniel.quarkus.web.graphql;

import com.lavalliere.daniel.quarkus.data.entity.Vendor;
import com.lavalliere.daniel.quarkus.services.VendorService;
import com.lavalliere.daniel.quarkus.web.graphql.input.VendorInput;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.graphql.*;

import java.util.List;

@RequiredArgsConstructor
@GraphQLApi
public class VendorResource {
    private final VendorService service;

    @Query("allVendors")
    @Description("Get all vendors available in the system")
    public List<Vendor> getAllVendors() {
        return service.getAllVendors();
    }

    @Mutation("addVendor")
    @Description("Add a vendor to the system")
    public Vendor addVendor(VendorInput input) {
        return service.addVendor(input.getEntity());
    }
    @Query("getVendor")
    @Description("Gets an individual vendor by ID")
    public Vendor getVendor(@Name("id")long id){
        return service.getVendor(id);
    }

    @Mutation("updateVendor")
    @Description("Updates an individual vendor")
    public Vendor updateVendor(Vendor updatedVendor){
        return service.updateVendor(updatedVendor);
    }

    @Mutation("deleteVendor")
    @Description("Deletes an individual vendor")
    public Vendor deleteVendor(@Name("id")long id){
        Vendor deletedVendor = service.getVendor(id);
        service.deleteVendor(id);
        return deletedVendor;
    }

}
