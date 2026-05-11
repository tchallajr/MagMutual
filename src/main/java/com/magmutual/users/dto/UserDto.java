package com.magmutual.users.dto;

import com.magmutual.users.model.User;
import java.time.LocalDate;

public record UserDto(
    long id,
    String firstName,
    String lastName,
    String email,
    String profession,
    LocalDate dateCreated,
    String country,
    String city
) {
    public static UserDto from(User u) {
        return new UserDto(u.getId(), u.getFirstname(), u.getLastname(), u.getEmail(),
            u.getProfession(), u.getDateCreated(), u.getCountry(), u.getCity());
    }
}
