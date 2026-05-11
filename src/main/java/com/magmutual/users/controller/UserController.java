package com.magmutual.users.controller;

import com.magmutual.users.dto.PageResponse;
import com.magmutual.users.dto.UserDto;
import com.magmutual.users.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
@Tag(name = "Users", description = "Search and filter users loaded from the provided CSV")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    @Operation(summary = "Get a user by ID")
    public UserDto getUser(@PathVariable @Min(1) long id) {
        return UserDto.from(userService.findById(id));
    }

    @GetMapping
    @Operation(summary = "List users with optional filters and pagination")
    public PageResponse<UserDto> listUsers(
        @RequestParam(required = false) String profession,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size
    ) {
        List<UserDto> dtos = userService.find(profession, from, to).stream()
            .map(UserDto::from)
            .toList();

        return PageResponse.of(dtos, page, size);
    }
}
