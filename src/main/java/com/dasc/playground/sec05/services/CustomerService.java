package com.dasc.playground.sec05.services;

import com.dasc.playground.sec05.dto.CustomerDto;
import com.dasc.playground.sec05.mapper.CustomerMapper;
import com.dasc.playground.sec05.repositories.CustomerRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {

  private final CustomerRepository customerRepository;

  public CustomerService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  public Flux<CustomerDto> getAllCustomers() {
    return customerRepository.findAll()
        .map(CustomerMapper::toDto);
  }

  public Mono<CustomerDto> getCustomerById(Integer id) {
    return customerRepository.findById(id)
        .map(CustomerMapper::toDto);
  }

  public Mono<CustomerDto> saveCustomer(Mono<CustomerDto> customerDto) {
    return customerDto
        .map(CustomerMapper::toEntity)
        .flatMap(customerRepository::save)
        .map(CustomerMapper::toDto);
  }

  public Mono<CustomerDto> updateCustomer(Integer id, Mono<CustomerDto> customerDto) {
    return customerRepository.findById(id)
        .flatMap(entity -> customerDto)
        .map(CustomerMapper::toEntity)
        .doOnNext(entity -> entity.setId(id))
        .flatMap(customerRepository::save)
        .map(CustomerMapper::toDto);
  }

  public Mono<Boolean> deleteCustomerById(Integer id) {
    return customerRepository.deleteCustomerById(id);
  }

  public Flux<CustomerDto> getAllCustomers(int page, int size) {
    return customerRepository.findBy(PageRequest.of(page - 1, size))
        .map(CustomerMapper::toDto);

  }
}
