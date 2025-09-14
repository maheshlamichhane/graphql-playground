package com.vinsguru.graphql_playground.sec01.lec02.service;

import com.vinsguru.graphql_playground.sec01.lec02.dto.AgeRangeFilter;
import com.vinsguru.graphql_playground.sec01.lec02.dto.Customers;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomersService {
    private final Flux<Customers> flux = Flux.just(
            Customers.create(1, "sam", 20, "atlanta"),
            Customers.create(2,"jake",10,"las vegas"),
            Customers.create(3, "mike", 15, "miami"),
            Customers.create(4, "john", 5, "houston")
    );

    public Flux<Customers> allCustomers(){
        return flux;
    }


    public Mono<Customers> customerById(Integer id){
        return flux.filter(c -> c.getId().equals(id)).next();
    }

    public Flux<Customers> nameContains(String name){
        return flux.filter(c -> c.getName().contains(name));
    }

    public Flux<Customers> withinAge(AgeRangeFilter filter){
        return flux.filter(c -> c.getAge() >= filter.getMinAge() && c.getAge() <= filter.getMaxAge());
    }

}
