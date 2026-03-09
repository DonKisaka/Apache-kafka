package com.example.kafka;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class KafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaApplication.class, args);
	}

    static final String TOPIC = "dog-adoption-requests";

    @Bean
    ApplicationRunner sender (KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate) {
        return args -> kafkaTemplate.send(TOPIC, new DogAdoptionRequest(1, "Donald"));
    }

    @KafkaListener(topics = TOPIC ,groupId = "mygroup")
    void listen(DogAdoptionRequest request) {
        System.out.println("Received: " + request);
    }

}



record DogAdoptionRequest(int dogId, String dogName) {}