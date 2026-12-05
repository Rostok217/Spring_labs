package com.example.spring2;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:labtest;DB_CLOSE_DELAY=-1")
class Spring2ApplicationTests {

    @Test
    void contextLoads() {
    }

}
