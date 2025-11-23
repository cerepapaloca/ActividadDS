package co.edu.unicartagena.entity;

import co.edu.unicartagena.valueobjects.DNI;
import co.edu.unicartagena.valueobjects.Email;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Person {
    private final DNI dni;
    private final Email email;
    private final String name;
    private final String lastName;

}
