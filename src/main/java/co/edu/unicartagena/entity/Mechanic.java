package co.edu.unicartagena.entity;

import co.edu.unicartagena.valueobjects.DNI;
import co.edu.unicartagena.valueobjects.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Mechanic extends Person {

    public Mechanic(DNI dni, Email email, String name, String lastName) {
        super(dni, email, name, lastName);
    }

    private Specialization specialization = Specialization.OTHER;

    public enum Specialization {
        ENGINES, BRAKES, ELECTRONICS, SUSPENSION, OTHER
    }
}
