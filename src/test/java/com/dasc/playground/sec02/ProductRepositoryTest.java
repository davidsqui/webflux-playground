package com.dasc.playground.sec02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dasc.playground.sec02.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import reactor.test.StepVerifier;

public class ProductRepositoryTest extends AbstractTest {

  private static final Logger log = LoggerFactory.getLogger(ProductRepositoryTest.class);

  @Autowired
  ProductRepository productRepository;

  @Test
  public void findByPriceBetween() {
    productRepository.findByPriceBetween(200, 500)
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
        .expectNextCount(4)
        .expectComplete()
        .verify();
  }

  @Test
  public void findByPageable() {
    productRepository.findBy(PageRequest.of(0, 2))
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
        .expectNextCount(2)
        .expectComplete()
        .verify();
  }

  @Test
  public void findByPageableWithSort() {
    productRepository.findBy(PageRequest.of(0, 2)
            .withSort(Sort.by("price").ascending()))
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
        .assertNext(product -> assertEquals(product.getPrice(), 200))
        .assertNext(product -> assertEquals(product.getPrice(), 250))
//        .assertNext(product -> assertEquals(product.getPrice(), 300))
        .expectComplete()
        .verify();
  }

}
