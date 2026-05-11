package com.magmutual.users.controller;

import com.magmutual.users.dto.TriviaDto;
import com.magmutual.users.service.TriviaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/trivia")
@RequiredArgsConstructor
@Tag(name = "Trivia Night Special", description = "Fun facts about the provided dataset")
public class TriviaController {

    private final TriviaService triviaService;

    @GetMapping
    @Operation(summary = "Jason's random fact factory")
    public TriviaDto random() {
        return triviaService.randomFact();
    }
}
