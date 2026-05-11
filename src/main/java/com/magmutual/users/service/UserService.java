package com.magmutual.users.service;

import com.magmutual.users.exception.UserNotFoundException;
import com.magmutual.users.model.User;
import com.opencsv.CSVReaderHeaderAware;
import jakarta.annotation.PostConstruct;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {
    @Value("${app.data.pattern}")
    private String dataPattern;

    private List<User> users = List.of();

    @PostConstruct
    void load() throws Exception {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] files = resolver.getResources(dataPattern);

        if (files.length == 0) {
            throw new IllegalStateException("No CSV files found");
        }

        List<User> loaded = new ArrayList<>();

        for (Resource file : files) {
            try (var reader = new CSVReaderHeaderAware(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
                Map<String, String> row;

                while ((row = reader.readMap()) != null) {
                    loaded.add(toUser(row));
                }
            }

            log.info("Read {}", file.getFilename());
        }

        users = List.copyOf(loaded);
        log.info("Loaded {} users from {} file(s)", users.size(), files.length);
    }

    private User toUser(Map<String, String> row) {
        return new User(
            Long.parseLong(row.get("id")),
            row.get("firstname"),
            row.get("lastname"),
            row.get("email"),
            row.get("profession"),
            LocalDate.parse(row.get("dateCreated")),
            row.get("country"),
            row.get("city")
        );
    }

    public List<User> all() {
        return users;
    }

    public User findById(long id) {
        return users.stream()
            .filter(u -> u.getId() == id)
            .findFirst()
            .orElseThrow(() -> new UserNotFoundException(id));
    }

    public List<User> find(String profession, LocalDate from, LocalDate to) {
        return users.stream()
            .filter(u -> profession == null || u.getProfession().equalsIgnoreCase(profession))
            .filter(u -> from == null || !u.getDateCreated().isBefore(from))
            .filter(u -> to == null || !u.getDateCreated().isAfter(to))
            .toList();
    }
}
