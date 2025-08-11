package com.dasc.playground.sec02.entities;

import java.time.Instant;
import java.util.UUID;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("customer_orders")
public class Order {

  @Id
  private UUID uuid;
  private Integer productId;
  private Integer customerId;
  private Integer amount;
  private Instant orderDate;

  public UUID getUuid() {
    return uuid;
  }

  public void setUuid(UUID uuid) {
    this.uuid = uuid;
  }

  public Integer getProductId() {
    return productId;
  }

  public void setProductId(Integer productId) {
    this.productId = productId;
  }

  public Integer getCustomerId() {
    return customerId;
  }

  public void setCustomerId(Integer customerId) {
    this.customerId = customerId;
  }

  public Integer getAmount() {
    return amount;
  }

  public void setAmount(Integer amount) {
    this.amount = amount;
  }

  public Instant getOrderDate() {
    return orderDate;
  }

  public void setOrderDate(Instant orderDate) {
    this.orderDate = orderDate;
  }

  @Override
  public String toString() {
    return "Order{" +
        "uuid=" + uuid +
        ", productId=" + productId +
        ", customerId=" + customerId +
        ", amount=" + amount +
        ", orderDate=" + orderDate +
        '}';
  }
}
