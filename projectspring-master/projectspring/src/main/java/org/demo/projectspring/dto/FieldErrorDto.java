package org.demo.projectspring.dto;

public record FieldErrorDto(
    String field,
    String message
) {}