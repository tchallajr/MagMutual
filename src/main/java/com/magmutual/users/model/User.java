package com.magmutual.users.model;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    private long id;
    private String firstname;
    private String lastname;
    private String email;
    private String profession;
    private LocalDate dateCreated;
    private String country;
    private String city;
}
