package com.example.counter.controller;

import com.example.counter.service.CounterService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/counter")
public class CounterController {

    private final CounterService counterService;

    public CounterController(CounterService counterService) {
        this.counterService = counterService;
    }

    // GET current count
    @GetMapping
    public int getCount() {
        return counterService.getCount();
    }

    // Increment
    @PostMapping("/increment")
    public int increment() {
        return counterService.increment();
    }

    // Decrement
    @PostMapping("/decrement")
    public int decrement() {
        return counterService.decrement();
    }

    // Reset
    @PostMapping("/reset")
    public int reset() {
        return counterService.reset();
    }
}