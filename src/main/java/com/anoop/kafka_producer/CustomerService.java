package com.anoop.kafka_producer;


import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class CustomerService {

    private KafkaTemplate<String, Customer> kafkaTemplate;

    

    public CustomerService(KafkaTemplate<String, Customer> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }



    public String addCustomers(List<Customer> customers) {

        for (Customer c : customers) {
            kafkaTemplate.send(KafkaConstants.TOPIC, c);
            System.out.println("Message published to Kafka : " + c);
        }

        return "Customer record added to Kafka Q successfully.";
    }
}
