package com.juanex.observer_pattern;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ObserverPatternApplication {

    public static void main(String[] args) {

       // SpringApplication.run(ObserverPatternApplication.class, args);
        var cliente = new Cliente("Juan", 100.00);

        Observer email = new NotificadorEmail();
        Observer sms = new NotificadorSMS();

        cliente.addObserver(email);
        cliente.addObserver(sms);

        cliente.setSaldo(1200.0);
        cliente.setSaldo(950.0);

    }

}
