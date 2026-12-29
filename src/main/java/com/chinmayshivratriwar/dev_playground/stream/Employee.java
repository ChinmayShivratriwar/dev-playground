package com.chinmayshivratriwar.dev_playground.stream;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    private int age;
}