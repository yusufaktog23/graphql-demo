package com.aktog.yusuf.graphqldemo;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

@Service
@NoArgsConstructor
public class CustomerService {

    static int id = 0;
    private static List<Customer> customers = new ArrayList<>();

    static {
        createCustomers(50);
    }

    public static Customer createCustomer(String name) {
        return Customer.create(++id, 1 + ThreadLocalRandom.current().nextInt(100), name, "dallas", name + "@gmail.com");
    }

    public static List<Customer> createCustomers(int numberOfCustomers) {
        customers = new ArrayList<>();
        IntStream.range(1, numberOfCustomers + 1).forEach(i -> customers.add(createCustomer("Customer" + i)));

        return customers;
    }

    public Customer getCustomerById(int id) {
        return customers.stream().filter(customer -> customer.getId() == id).findFirst().orElse(null);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void deleteCustomer(int id) {
        customers.removeIf(customer -> customer.getId() == id);
        System.out.println(id + " has been deleted");
    }

    public List<Customer> filterByName(String name) {
        return customers.stream().filter(customer -> customer.getName().toUpperCase().contains(name.toUpperCase())).toList();
    }

    public List<Customer> filterByAgeRange(AgeRangeFilter ageRangeFilter) {
        return customers.stream()
                .filter(customer -> customer.getAge() < ageRangeFilter.getMaxAge())
                .filter(customer -> customer.getAge() > ageRangeFilter.getMinAge())
                .toList();
    }
}
