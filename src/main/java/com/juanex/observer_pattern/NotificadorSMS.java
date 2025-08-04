package com.juanex.observer_pattern;

public class NotificadorSMS  implements Observer {

    @Override
    public void update(Cliente cliente) {
    System.out.println("SMS: El ciente " + cliente.getNombre()
    + " tiene un nuevo saldo: " + cliente.getSaldo());
    }
}
