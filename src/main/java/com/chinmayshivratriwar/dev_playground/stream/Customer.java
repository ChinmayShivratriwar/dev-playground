package com.chinmayshivratriwar.dev_playground.stream;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class Customer {
    List<String> phoneNumbers;
}
