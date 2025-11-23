package co.edu.unicartagena.entity;

import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class Replacement {
    private final UUID id;
    private final String name;
    private final String brand;
    private int amount;
    private int cost;

}
