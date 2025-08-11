package com.dasc.playground.sec02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dasc.playground.sec02.repositories.OrderRepository;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.test.StepVerifier;

public class OrderRepositoryTest extends AbstractTest {

  private static final Logger log = LoggerFactory.getLogger(OrderRepositoryTest.class);

  @Autowired
  private OrderRepository orderRepository;

  @Test
  public void getProductsOrderedByCustomer() {
    orderRepository.getProductsOrderedByCustomer("sam")
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
        .expectNextCount(2)
        .expectComplete()
        .verify();
  }

  @Test
  public void getOrderDetailsByProduct() {
    orderRepository.getOrderDetailsByProduct("iphone 20")
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
//        .expectNextCount(2)
        .assertNext(detail -> assertEquals(975, detail.amount()))
        .assertNext(detail -> assertEquals(950, detail.amount()))
        .expectComplete()
        .verify();
  }
}
