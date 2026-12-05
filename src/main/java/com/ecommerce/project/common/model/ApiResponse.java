package com.ecommerce.project.common.model;

public record ApiResponse(
        String message,
        boolean status
) {
}
