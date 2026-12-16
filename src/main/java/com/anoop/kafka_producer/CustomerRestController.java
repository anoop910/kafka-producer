package com.anoop.kafka_producer;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerRestController {

    private CustomerService service;

    public CustomerRestController(CustomerService service) {
        this.service = service;
    }

    @PostMapping(value = "/add-customer", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> addCustomers(@RequestBody List<Customer> customers) {
        String msg = service.addCustomers(customers);
        return ResponseEntity.ok(msg);
    }
}