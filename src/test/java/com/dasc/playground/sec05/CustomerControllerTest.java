package com.dasc.playground.sec05;

import com.dasc.playground.sec05.dto.CustomerDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.reactive.server.WebTestClient;

@AutoConfigureWebTestClient
@SpringBootTest(properties = "sec=sec05")
public class CustomerControllerTest {

    @Autowired
    private WebTestClient client;

    @Test
    void unauthorizedWhenNoToken() {
        this.client.get()
                .uri("/customers")
                .exchange()
                .expectStatus().isUnauthorized();
    }

    @Test
    void unauthorizedWhenInvalidToken() {
        validateGet("invalid", HttpStatus.UNAUTHORIZED);
    }

    @Test
    void standardCategory() {
        validateGet("secret123", HttpStatus.OK);
        validatePost("secret123", HttpStatus.FORBIDDEN);
    }

    @Test
    void primeCategory() {
        validateGet("secret456", HttpStatus.OK);
        validatePost("secret456", HttpStatus.OK);
    }

    private void validateGet(String token, HttpStatus expectedStatus) {
        this.client.get()
                .uri("/customers")
                .header("auth-token", token)
                .exchange()
                .expectStatus().isEqualTo(expectedStatus);
    }

    private void validatePost(String token, HttpStatus expectedStatus) {
        var dto = new CustomerDto(null, "test", "test@gmail.com");
        this.client.post()
                .uri("/customers")
                .header("auth-token", token)
                .bodyValue(dto)
                .exchange()
                .expectStatus().isEqualTo(expectedStatus);
    }
}
