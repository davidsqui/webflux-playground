package com.dasc.playground.sec02.repositories;

import com.dasc.playground.sec02.entities.Customer;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface CustomerRepository extends ReactiveCrudRepository<Customer, Integer> {

  Flux<Customer> findByName(String name);

  Flux<Customer> findByEmailEndingWith(String email);

}
