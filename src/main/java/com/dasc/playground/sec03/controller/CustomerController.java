package com.dasc.playground.sec03.controller;

import com.dasc.playground.sec03.dto.CustomerDto;
import com.dasc.playground.sec03.services.CustomerService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("customers")
public class CustomerController {

  private final CustomerService customerService;

  public CustomerController(CustomerService customerService) {
    this.customerService = customerService;
  }

  @GetMapping
  public Flux<CustomerDto> getAllCustomers() {
    return customerService.getAllCustomers();
  }

  @GetMapping("paginated")
  public Mono<List<CustomerDto>> getAllCustomersPaginated(
      @RequestParam(value = "page", defaultValue = "1") int page,
      @RequestParam(value = "size", defaultValue = "3") int size
  ) {
    return customerService.getAllCustomers(page, size)
        .collectList();
  }

  @GetMapping("{id}")
  public Mono<ResponseEntity<CustomerDto>> getCustomer(@PathVariable Integer id) {
    return customerService.getCustomerById(id)
        .map(ResponseEntity::ok)
        .defaultIfEmpty(ResponseEntity.notFound().build());
  }

  @PostMapping
  public Mono<CustomerDto> saveCustomer(@RequestBody Mono<CustomerDto> customerDto) {
    return customerService.saveCustomer(customerDto);
  }

  @PutMapping("{id}")
  public Mono<ResponseEntity<CustomerDto>> updateCustomer(@PathVariable Integer id,
      @RequestBody Mono<CustomerDto> customerDto) {
    return customerService.updateCustomer(id, customerDto)
        .map(ResponseEntity::ok)
        .defaultIfEmpty(ResponseEntity.notFound().build());
  }

  @DeleteMapping("{id}")
  public Mono<ResponseEntity<Void>> deleteCustomer(@PathVariable Integer id) {
    return customerService.deleteCustomerById(id)
        .filter(b -> b)
        .map(b -> ResponseEntity.ok().<Void>build())
        .defaultIfEmpty(ResponseEntity.notFound().build());

  }
}
