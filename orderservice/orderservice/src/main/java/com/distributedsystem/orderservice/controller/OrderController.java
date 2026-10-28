package com.distributedsystem.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    RestTemplate restTemplate;
    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id){
        String response = restTemplate.getForObject("http://localhost:8082/products/"+id,String.class);
        System.out.println("Response from product Api called from order service: "+ response);
        return ResponseEntity.ok("Order call successful" + id);
    }



}
