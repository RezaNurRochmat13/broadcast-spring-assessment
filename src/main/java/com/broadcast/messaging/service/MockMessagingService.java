package com.broadcast.messaging.service;

import com.broadcast.messaging.model.Customer;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MockMessagingService {

    private final Random random = new Random();

    public boolean sendMessage(Customer customer) {
        try {
            int delay = 1000 + random.nextInt(1000);
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 10% failure
        return random.nextInt(10) != 0;
    }
}
