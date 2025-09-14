package com.vinsguru.graphql_playground.sec01.lec03.controller;

import com.vinsguru.graphql_playground.sec01.lec03.dto.Customer;
import com.vinsguru.graphql_playground.sec01.lec03.dto.CustomerOrderDto;
import com.vinsguru.graphql_playground.sec01.lec03.service.CustomerService;
import com.vinsguru.graphql_playground.sec01.lec03.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService service;

    @Autowired
    private OrderService orderService;


    @SchemaMapping(
            typeName = "Query"
    )
    public Flux<Customer> customers(){

        return this.service.allCustomers();
    }


    @SchemaMapping(
            typeName = "Customer"
    )
    public Flux<CustomerOrderDto> orders(Customer customer){
        return this.orderService.ordersByCustomerName(customer.getName());
    }



    // to solve a n+1 problems
//    @BatchMapping(typeName="Query")
//    public Flux<CustomerOrderDto> orders(List<Customer> list){
//        return this.orderService.ordersByCustomerName(list);
//    }




}
