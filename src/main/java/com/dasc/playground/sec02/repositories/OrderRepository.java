package com.dasc.playground.sec02.repositories;

import com.dasc.playground.sec02.dto.OrderDetail;
import com.dasc.playground.sec02.entities.Order;
import com.dasc.playground.sec02.entities.Product;
import java.util.UUID;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface OrderRepository extends ReactiveCrudRepository<Order, UUID> {


  @Query("""
      SELECT
          p.*
       FROM
          customers c
       INNER JOIN customer_orders co ON c.id = co.customer_id
       INNER JOIN products p ON co.product_id = p.id
       WHERE
          c.name = :name""")
  Flux<Product> getProductsOrderedByCustomer(String name);

  @Query("""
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
      ORDER BY co.amount DESC""")
  Flux<OrderDetail> getOrderDetailsByProduct(String description);

}
