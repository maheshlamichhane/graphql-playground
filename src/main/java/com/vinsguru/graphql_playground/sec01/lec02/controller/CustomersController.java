package com.vinsguru.graphql_playground.sec01.lec02.controller;

import com.vinsguru.graphql_playground.sec01.lec02.dto.AgeRangeFilter;
import com.vinsguru.graphql_playground.sec01.lec02.dto.Customers;
import com.vinsguru.graphql_playground.sec01.lec02.service.CustomersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//@Controller
public class CustomersController {

    @Autowired
    private CustomersService service;


    @QueryMapping
    public Flux<Customers> customers(){
        return this.service.allCustomers();
    }

    @QueryMapping
    public Mono<Customers> customerById(@Argument  Integer id){
        return this.service.customerById(id);
    }

    @QueryMapping
    public Flux<Customers> customersNameContains(@Argument  String name){
        return this.service.nameContains(name);
    }

    @QueryMapping
    public Flux<Customers> customersByAgeRange(@Argument AgeRangeFilter filter){
        return this.service.withinAge(filter);
    }



}
