package com.magmutual.users.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.magmutual.users.exception.UserNotFoundException;
import java.time.LocalDate;
import java.util.List;

import com.magmutual.users.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Autowired
    UserService userService;

    @Test
    void findById_existingReturnUser() {
        User user = userService.findById(100);

        assertThat(user.getFirstname()).isEqualTo("Andree");
    }

    @Test
    void findById_missingThrows() {
        assertThatThrownBy(() -> userService.findById(99_999))
            .isInstanceOf(UserNotFoundException.class);
    }

    @Test
    void findByProfession_returnMatchingUsers() {
        List<User> doctors = userService.find("doctor", null, null);

        assertThat(doctors).isNotEmpty();
        assertThat(doctors).allMatch(u -> u.getProfession().equals("doctor"));
    }

    @Test
    void findByDateRange_returnUsersInRange() {
        List<User> usersFromJan2020 = userService.find(null,
            LocalDate.parse("2020-01-01"), LocalDate.parse("2020-01-31"));

        assertThat(usersFromJan2020).isNotEmpty();
        assertThat(usersFromJan2020).allMatch(u ->
            u.getDateCreated().getYear() == 2020 && u.getDateCreated().getMonthValue() == 1);
    }
}
