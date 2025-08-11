package com.dasc.playground.sec05.advice;

import com.dasc.playground.sec05.exceptions.CustomerNotFoundException;
import com.dasc.playground.sec05.exceptions.InvalidInputException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebExceptionHandler;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.nio.charset.StandardCharsets;

//@Order(-2)
@ControllerAdvice
//public class ApplicationExceptionHandler implements WebExceptionHandler {
public class ApplicationExceptionHandler {

    private final ObjectMapper mapper = new ObjectMapper();


    @ExceptionHandler(CustomerNotFoundException.class)
    public ProblemDetail handleException(CustomerNotFoundException ex) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setType(URI.create("http://example.com/problems/customer-not-found"));
        problem.setTitle("Customer not found");
        return problem;
    }

    @ExceptionHandler(InvalidInputException.class)
    public ProblemDetail handleException(InvalidInputException ex) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problem.setType(URI.create("http://example.com/problems/invalid-input"));
        problem.setTitle("Invalid input");
        return problem;
    }

//    @Override
//    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
//        HttpStatus status = ex instanceof ResponseStatusException rse
//                ? HttpStatus.valueOf(rse.getStatusCode().value())
//                : HttpStatus.INTERNAL_SERVER_ERROR;
//
//        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, ex.getMessage());
//        pd.setTitle("Error");
//        pd.setType(URI.create("http://example.com/problems/unexpected"));
//
//        exchange.getResponse().setStatusCode(status);
//        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_PROBLEM_JSON);
//
//        byte[] bytes;
//        try {
//            bytes = mapper.writeValueAsBytes(pd);
//        } catch (JsonProcessingException e) {
//            bytes = ("{\"title\":\"Error\",\"status\":" + status.value() + "}").getBytes(StandardCharsets.UTF_8);
//        }
//
//        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
//        return exchange.getResponse().writeWith(Mono.just(buffer));
//    }


}
