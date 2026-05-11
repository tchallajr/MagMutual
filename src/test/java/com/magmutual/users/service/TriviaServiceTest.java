package com.magmutual.users.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.magmutual.users.dto.TriviaDto;
import org.junit.jupiter.api.RepeatedTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TriviaServiceTest {

    @Autowired
    TriviaService triviaService;

    @RepeatedTest(25)
    void randomFact_returnsNonEmptyString() {
        TriviaDto fact = triviaService.randomFact();

        assertThat(fact).isNotNull();
        assertThat(fact.fact()).isNotBlank();
    }
}
