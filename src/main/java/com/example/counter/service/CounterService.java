package com.example.counter.service;

import org.springframework.stereotype.Service;

@Service
public class CounterService {

    private int count = 0;

    public int getCount() {
        return count;
    }

    public int increment() {
        return ++count;
    }

    public int decrement() {
        return --count;
    }

    public int reset() {
        count = 0;
        return count;
    }
}