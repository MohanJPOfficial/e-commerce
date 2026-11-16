package com.ecommerce.project.model;

public record ApiResponse(
        String message,
        boolean status
) {
}
