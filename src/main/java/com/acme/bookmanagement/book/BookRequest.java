package com.acme.bookmanagement.book;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record BookRequest(@NotBlank @Size(max=180) String title,@NotBlank @Size(max=120) String author,@NotBlank @Pattern(regexp="^[0-9Xx-]{10,20}$") String isbn,@NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) BigDecimal price,@Pattern(regexp="AVAILABLE|OUT_OF_STOCK") String status) {}
