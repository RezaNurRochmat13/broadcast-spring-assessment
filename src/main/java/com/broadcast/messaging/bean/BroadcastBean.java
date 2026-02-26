package com.broadcast.messaging.bean;

import com.broadcast.messaging.model.Customer;
import com.broadcast.messaging.service.BroadcastService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Component
@ViewScoped
public class BroadcastBean implements Serializable {

    private List<Customer> customers;
    private AtomicInteger progress = new AtomicInteger(0);
    private AtomicBoolean running = new AtomicBoolean(false);

    @Autowired
    private BroadcastService broadcastService;

    @PostConstruct
    public void init() {
        customers = IntStream.rangeClosed(1, 10)
                .mapToObj(i -> new Customer(
                        "Customer " + i,
                        "08123" + i,
                        "Pending"))
                .collect(Collectors.toList());
    }

    public void startBroadcast() {
        progress.set(0);
        running.set(true);

        customers.forEach(c -> c.setStatus("Pending"));

        broadcastService.broadcast(customers, progress, running);
    }

    public int getProgressPercent() {
        return (int) ((progress.get() / (double) customers.size()) * 100);
    }

    public boolean isRunning() {
        return running.get();
    }

    // getters
    public List<Customer> getCustomers() {
        return customers;
    }
}