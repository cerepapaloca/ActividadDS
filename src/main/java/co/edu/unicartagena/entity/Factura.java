package co.edu.unicartagena.entity;

import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class Factura {
    private final UUID uuid;
    private final Client associatedClient;
    private final long date;
    private int cost;
    private MethodPage methodPage;

    public enum MethodPage {
        CASH, CREDIT_CARD, BANK_TRANSFER
    }
}
