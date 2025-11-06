package com.example.service;

public class GreetingServiceImpl implements GreetingService {
    @Override
    public String greet(String name) {
        return "Hola, " + name + " desde el servicio OSGi!";
    }
}