package com.dasc.playground.sec02;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "sec=sec02",
//    "logging.level.org.springframework.r2dbc=DEBUG"
})
public abstract class AbstractTest {

}