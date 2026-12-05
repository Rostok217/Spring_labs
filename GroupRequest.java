package com.example.spring2.api.dto;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
public record GroupRequest(@NotBlank(message="Назва групи обов'язкова") @Schema(description="Унікальна назва навчальної групи") @Size(max=100) String name) {}
