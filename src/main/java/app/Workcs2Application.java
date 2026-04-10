package app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import app.domain.model.CuentaBancaria;
import app.domain.model.Transferencia;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Workcs2Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Workcs2Application.class, args);
    }

    @Override
    public void run(String... args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("001", "123");
        CuentaBancaria cuenta2 = new CuentaBancaria("002", "456");

        cuenta1.depositar(500);

        Transferencia t = new Transferencia(1, cuenta1, cuenta2, 200);
        t.ejecutar();

        System.out.println("Saldo cuenta 1: " + cuenta1.getSaldo());
        System.out.println("Saldo cuenta 2: " + cuenta2.getSaldo());
    }
}