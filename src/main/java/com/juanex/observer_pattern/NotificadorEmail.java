package com.juanex.observer_pattern;

public class NotificadorEmail implements Observer {

    @Override
    public void update(Cliente cliente) {
        System.out.println("Email: El cliente "+ cliente.getNombre() + " ahora tiene un saldo de "
        + cliente.getSaldo());
    }
}
