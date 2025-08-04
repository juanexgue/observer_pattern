package com.juanex.observer_pattern;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private double saldo;

    private final List<Observer> observers = new ArrayList<>();

    public Cliente(String nombre, double saldo) {
          this.nombre = nombre;
          this.saldo = saldo;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
        System.out.println("Nuevo saldo de "+ this.nombre + " : " + this.saldo);
        notifyObservers();
    }

    public String getNombre() {
        return nombre;
    }

    public double getSaldo() {
        return saldo;
    }
}
