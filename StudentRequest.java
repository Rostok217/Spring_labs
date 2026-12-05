package com.example.spring2.api.dto;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
public record StudentRequest(
  @NotBlank(message="Ім'я обов'язкове") @Schema(description="Ім’я студента") @Size(max=100) String firstName,
  @NotBlank(message="Прізвище обов'язкове") @Schema(description="Прізвище студента") @Size(max=100) String lastName,
  @NotNull(message="Потрібно вказати groupId") @Schema(description="ID існуючої групи") Long groupId) {}
