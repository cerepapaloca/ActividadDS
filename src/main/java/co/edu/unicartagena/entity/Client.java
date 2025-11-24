package co.edu.unicartagena.entity;

import co.edu.unicartagena.valueobjects.DNI;
import co.edu.unicartagena.valueobjects.Email;

public class Client extends Person {

    public Client(DNI dni, Email email, String name, String lastName) {
        super(dni, email, name, lastName);
    }
}
