package com.chinmayshivratriwar.dev_playground.stream;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class Product{
    private int id;
    private String name;
    private double price;
}
