package com.dasc.playground.sec03.mapper;

import com.dasc.playground.sec03.dto.CustomerDto;
import com.dasc.playground.sec03.entities.Customer;

public class CustomerMapper {

  public static Customer toEntity(CustomerDto customerDto) {
    var customer = new Customer();
    customer.setId(customerDto.id());
    customer.setName(customerDto.name());
    customer.setEmail(customerDto.email());
    return customer;
  }

  public static CustomerDto toDto(Customer customer) {
    return new CustomerDto(customer.getId(), customer.getName(), customer.getEmail());
  }
}
