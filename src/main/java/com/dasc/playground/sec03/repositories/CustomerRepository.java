package com.dasc.playground.sec03.repositories;

import com.dasc.playground.sec03.entities.Customer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerRepository extends ReactiveCrudRepository<Customer, Integer> {

  @Modifying
  @Query("DELETE FROM customers WHERE id = :id")
  Mono<Boolean> deleteCustomerById(Integer id);

  Flux<Customer> findBy(Pageable pageable);

}
