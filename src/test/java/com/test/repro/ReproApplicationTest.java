package com.test.repro;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(classes = ReproApplication.class)
@TestPropertySource(properties = {
    "logging.level.org.hibernate.SQL=DEBUG",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
public class ReproApplicationTest {

    @Test
    public void contextLoads() {
        // This test should trigger the IndexOutOfBoundsException
        // when Hibernate tries to process the MigrationEntity
    }
}
