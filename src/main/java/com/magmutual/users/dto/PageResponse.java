package com.magmutual.users.dto;

import java.util.List;

public record PageResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages
) {
    public static <T> PageResponse<T> of(List<T> all, int page, int size) {
        int total = all.size();
        int totalPages = total == 0 ? 0 : (int) Math.ceil((double) total / size);
        int start = Math.min(page * size, total);
        int end = Math.min(start + size, total);
        return new PageResponse<>(all.subList(start, end), page, size, total, totalPages);
    }
}
