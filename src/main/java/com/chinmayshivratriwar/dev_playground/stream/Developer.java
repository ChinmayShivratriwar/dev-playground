package com.chinmayshivratriwar.dev_playground.stream;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
class Developer {

    private int id;
    private String name;
    private List<String> skills;

    // constructors, getters, setters
}
