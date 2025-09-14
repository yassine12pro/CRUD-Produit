package org.example.crudproduitsb.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductRequest {
    @NotBlank
    private String name;

    private String description;

    @NotNull @PositiveOrZero
    private Double price;

    @NotNull
    @Min(0)
    private Integer stock;
}