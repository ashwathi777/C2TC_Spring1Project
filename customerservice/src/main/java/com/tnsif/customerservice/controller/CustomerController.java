package com.tnsif.customerservice.controller;

import com.tnsif.customerservice.entity.Customer;
import com.tnsif.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET all customers → browser-friendly
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // GET customer by ID → /api/customers/1
    @GetMapping("/{cid}")
    public Customer getCustomerById(@PathVariable int cid) {
        return customerService.getCustomerById(cid);
    }

    // POST create customer → /api/customers
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    // PUT update customer → /api/customers/1
    @PutMapping("/{cid}")
    public Customer updateCustomer(@PathVariable int cid, @RequestBody Customer customer) {
        return customerService.updateCustomer(cid, customer);
    }

    // DELETE customer → /api/customers/1
    @DeleteMapping("/{cid}")
    public void deleteCustomer(@PathVariable int cid) {
        customerService.deleteCustomer(cid);
    }
}
