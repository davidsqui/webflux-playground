package com.dasc.playground.sec02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.dasc.playground.sec02.dto.OrderDetail;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.test.StepVerifier;

public class DatabaseClientTest extends AbstractTest {

  private static final Logger log = LoggerFactory.getLogger(DatabaseClientTest.class);

  @Autowired
  private DatabaseClient databaseClient;

  @Test
  public void orderDetailsByProduct() {
    var query = """
          SELECT
        co.order_id,
        c.name AS customer_name,
        p.description AS product_name,
        co.amount,
        co.order_date
            FROM
        customers c
        INNER JOIN customer_orders co ON c.id = co.customer_id
        INNER JOIN products p ON p.id = co.product_id
            WHERE
        p.description = :description
        ORDER BY co.amount DESC
        """;

    databaseClient.sql(query)
        .bind("description", "iphone 20")
        .mapProperties(OrderDetail.class)
        .all()
        .doOnNext(product -> log.info(product.toString()))
        .as(StepVerifier::create)
        .assertNext(detail -> assertEquals(975, detail.amount()))
        .assertNext(detail -> assertEquals(950, detail.amount()))
        .expectComplete()
        .verify();
  }

}
