package com.aktog.yusuf.graphqldemo;


import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class CustomerController {
    private CustomerService customerService;

    @QueryMapping("customers")
    public List<Customer> getAllCustomers() {
        return customerService.getCustomers();
    }

    @QueryMapping("customerById")
    public Customer getCustomerById(@Argument Integer id) {
        return customerService.getCustomerById(id);
    }

    @QueryMapping("filterByName")
    public List<Customer> filterByName(@Argument String name) {
        return customerService.filterByName(name);
    }

    @QueryMapping("createCustomers")
    public List<Customer> createDummyCustomers(@Argument Integer numberOfCustomers) {
        return CustomerService.createCustomers(numberOfCustomers);
    }

    @QueryMapping
    public List<Customer> filterByAgeRange(@Argument(name = "range") AgeRangeFilter ageRangeFilter) {
        return customerService.filterByAgeRange(ageRangeFilter);
    }
}
