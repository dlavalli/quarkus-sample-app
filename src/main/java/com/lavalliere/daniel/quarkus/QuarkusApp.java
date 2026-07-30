package com.lavalliere.daniel.quarkus;

import com.lavalliere.daniel.quarkus.data.entity.Customer;
import com.lavalliere.daniel.quarkus.data.entity.Service;
import com.lavalliere.daniel.quarkus.data.entity.Vendor;
import com.lavalliere.daniel.quarkus.data.repository.CustomerRepository;
import com.lavalliere.daniel.quarkus.data.repository.ServiceRepository;
// import com.lavalliere.daniel.quarkus.util.GreetingUtil;
import com.lavalliere.daniel.quarkus.data.repository.VendorRepository;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.control.ActivateRequestContext;

import java.util.List;

@QuarkusMain // Command line version of app
public class QuarkusApp implements QuarkusApplication {

//    private final GreetingUtil greetingUtil;
//    public QuarkusApp(GreetingUtil greetingUtil) {
//        super();
//        this.greetingUtil = greetingUtil;
//    }

    private final ServiceRepository serviceRepository;
    private final CustomerRepository customerRepository;
    private final VendorRepository vendorRepository;
    public QuarkusApp(
        ServiceRepository serviceRepository,
        CustomerRepository customerRepository,
        VendorRepository vendorRepository
        ) {
        this.serviceRepository = serviceRepository;
        this.customerRepository = customerRepository;
        this.vendorRepository = vendorRepository;
    }

    // because NOT currently in the context of a request, we need to run a transaction
    // OR use @ActivateRequestContext which indicate that a request context should be activated
    // when this method is invoked. The request context will be activated before the method is called,
    // and deactivated when the method invocation is complete (regardless of any exceptions being thrown).
    // If the context is already active, it is ignored, neither activated nor deactivated.
    @ActivateRequestContext
    @Override
    public int run(String... args) throws Exception {
        // System.out.println(greetingUtil.getGreeting());
        // greetingUtil.fizzbuzz();

        // Version without Panache
        // List<Service> services = serviceRepository.getAllServices();

        List<Service> services = serviceRepository.listAll();
        services.forEach(System.out::println);

        System.out.println("===========================================");
        Service service = serviceRepository.findById(2L);
        System.out.println(service);

        System.out.println("===========================================");
        //List<Customer> customers =customerRepository.listAll();
        //customers.forEach(System.out::println);
        System.out.println(customerRepository.findByEmail("pellentesque@Donecest.net"));
        //List<Vendor> vendors = vendorRepository.listAll();
        //vendors.forEach(System.out::println);
        System.out.println(vendorRepository.findByEmail("jdaniels9@netlog.com"));
        System.out.println(vendorRepository.findByName("realbuzz"));

        return 0;
    }
}
