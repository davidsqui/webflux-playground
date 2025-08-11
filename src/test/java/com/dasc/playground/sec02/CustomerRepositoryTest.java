package com.dasc.playground.sec02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.dasc.playground.sec02.entities.Customer;
import com.dasc.playground.sec02.repositories.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.test.StepVerifier;

public class CustomerRepositoryTest extends AbstractTest {

  private static final Logger log = LoggerFactory.getLogger(CustomerRepositoryTest.class);

  @Autowired
  private CustomerRepository customerRepository;

  @Test
  public void findAll() {
    customerRepository.findAll()
        .doOnNext(customer -> log.info(customer.toString()))
        .as(StepVerifier::create)
        .expectNextCount(10)
        .expectComplete()
        .verify();
  }

  @Test
  public void findById() {
    customerRepository.findById(2)
        .doOnNext(customer -> log.info(customer.toString()))
        .as(StepVerifier::create)
        .assertNext(customer -> assertEquals("mike", customer.getName()))
        .expectComplete()
        .verify();
  }

  @Test
  public void findByName() {
    customerRepository.findByName("jake")
        .doOnNext(customer -> log.info(customer.toString()))
        .as(StepVerifier::create)
        .assertNext(customer -> assertEquals("jake", customer.getName()))
        .expectComplete()
        .verify();
  }

  @Test
  public void findByEmailEndingWith() {
    customerRepository.findByEmailEndingWith("ke@gmail.com")
        .doOnNext(customer -> log.info(customer.toString()))
        .as(StepVerifier::create)
        .expectNextCount(2)
        .expectComplete()
        .verify();
  }

  @Test
  public void insertAndDelete() {
    var customer = new Customer();
    customer.setName("test");
    customer.setEmail("test@gmail.com");

    customerRepository.save(customer)
        .doOnNext(c -> log.info(c.toString()))
        .as(StepVerifier::create)
        .assertNext(c -> assertNotNull(c.getId()))
        .expectComplete()
        .verify();

    customerRepository.count()
        .as(StepVerifier::create)
        .expectNext(11L)
        .expectComplete()
        .verify();

    customerRepository.deleteById(11)
        .then(customerRepository.count())
        .as(StepVerifier::create)
        .expectNext(10L)
        .verifyComplete();
  }

  @Test
  public void update() {

    customerRepository.findByName("ethan")
        .doOnNext(customer -> customer.setName("noel"))
        .flatMap(customerRepository::save)
        .doOnNext(customer -> log.info(customer.toString()))
        .as(StepVerifier::create)
        .assertNext(customer -> assertEquals("noel", customer.getName()))
        .expectComplete()
        .verify();
  }

}
