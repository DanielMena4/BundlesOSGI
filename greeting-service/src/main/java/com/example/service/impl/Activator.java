package com.example.service.impl;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;

import com.example.service.GreetingService;
import com.example.service.GreetingServiceImpl;

public class Activator implements BundleActivator {
    @Override
    public void start(BundleContext context) {
        System.out.println("Iniciando GreetingService...");
        GreetingService service = new GreetingServiceImpl();
        context.registerService(GreetingService.class.getName(), service, null);
        System.out.println("GreetingService registrado correctamente.");
    }

    @Override
    public void stop(BundleContext context) {
        System.out.println("Deteniendo GreetingService...");
    }
}