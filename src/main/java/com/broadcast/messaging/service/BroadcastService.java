package com.broadcast.messaging.service;

import com.broadcast.messaging.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BroadcastService {

    @Autowired
    private MockMessagingService messagingService;

    @Async("broadcastExecutor")
    public CompletableFuture<Void> broadcast(List<Customer> customers,
                                             AtomicInteger progress,
                                             AtomicBoolean running) {

        int total = customers.size();

        for (Customer c : customers) {
            boolean success = messagingService.sendMessage(c);
            c.setStatus(success ? "Success" : "Failed");
            progress.incrementAndGet();
        }

        running.set(false);
        return CompletableFuture.completedFuture(null);
    }
}
