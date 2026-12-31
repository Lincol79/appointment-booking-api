package com.lincoln.appointment_booking_api.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @GetMapping("/ping")
    public Map<String, String> ping() {
        return Map.of("status", "running");
    }
    @GetMapping("/hello")
    public Map<String, String> hello(){
        return Map.of("message","hola");
    }
}
