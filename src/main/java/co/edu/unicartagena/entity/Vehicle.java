package co.edu.unicartagena.entity;

import co.edu.unicartagena.valueobjects.Plate;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Data
@RequiredArgsConstructor
public class Vehicle {
    private final Plate plate;
    private final Person owner;
    private final UUID id;
    private float mileage;
    private String model;
}
