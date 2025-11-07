package com.ttice.icewkment;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;

@SpringBootTest(classes = IceWkMentApplicationTests.TestConfig.class)
class IceWkMentApplicationTests {

    @SpringBootConfiguration
    @EnableAutoConfiguration
    static class TestConfig {
        // minimal test configuration to bootstrap Spring Boot context for module tests
    }

    @Test
    void contextLoads() {
    }

}
