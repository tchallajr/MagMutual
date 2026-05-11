package com.magmutual.users.service;

import com.magmutual.users.dto.TriviaDto;
import com.magmutual.users.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TriviaService {
    private final UserService userService;
    private final Random random = new Random();

    /*
    Hi! You guys told me to have some fun with this and create a new endpoint.
    This is what I came up with. I looked up some random jokes online, then made them
    about the provided user base. I wish I was this funny. Hope you had a chuckle though!
     */

    public TriviaDto randomFact() {
        List<Supplier<String>> generators = List.of(
            this::randomSpotlight,
            this::popularProfession,
            this::gmailShare,
            this::yearJoined
        );

        return new TriviaDto(generators.get(random.nextInt(generators.size())).get());
    }

    private List<User> users() {
        return userService.all();
    }

    private String randomSpotlight() {
        var u = users().get(random.nextInt(users().size()));
        return "Spotlight: %s %s, a %s in %s, %s. We know nothing further."
            .formatted(u.getFirstname(), u.getLastname(), u.getProfession(), u.getCity(), u.getCountry());
    }

    private String popularProfession() {
        var top = users().stream()
            .collect(Collectors.groupingBy(User::getProfession, Collectors.counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue()).orElseThrow();

        long pct = (top.getValue() * 100) / users().size();

        return String.format("%s make up %d%% of our user base. " +
                "Either we attract a type, or we *are* the type.", capitalize(plural(top.getKey())), pct);
    }

    private String gmailShare() {
        long gmail = users().stream()
            .filter(u -> u.getEmail() != null && u.getEmail().toLowerCase().endsWith("@gmail.com"))
            .count();
        long pct = (gmail * 100) / users().size();

        return String.format("%d%% of users have Gmail addresses. " +
                "Privacy advocates: kindly look away.", pct);
    }

    private String yearJoined() {
        var entries = new ArrayList<>(users().stream()
            .collect(Collectors.groupingBy(u -> u.getDateCreated().getYear(), Collectors.counting()))
            .entrySet());
        var pick = entries.get(random.nextInt(entries.size()));

        return String.format("%d users joined in %d. That was a year, alright.",
                pick.getValue(), pick.getKey());
    }

    private String plural(String word) {
        return word.endsWith("s") ? word : word + "s";
    }

    private String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
