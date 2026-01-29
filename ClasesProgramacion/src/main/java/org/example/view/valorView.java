package org.example.view;

import org.example.controller.valorController;
import org.example.model.valor;

import java.util.Scanner;

import java.util.Scanner;

public class valorView {

    public void iniciar() {
        Scanner sc = new Scanner(System.in);

        valor modelo = new valor();
        valorController controller = new valorController(modelo);

        System.out.print("Ingrese valor 1: ");
        double v1 = sc.nextDouble();

        System.out.print("Ingrese valor 2: ");
        double v2 = sc.nextDouble();

        System.out.print("Ingrese valor 3: ");
        double v3 = sc.nextDouble();

        controller.setValores(v1, v2, v3);

        System.out.println("Suma: " + controller.obtenerSuma());
        System.out.println("Promedio: " + controller.obtenerPromedio());
        System.out.println("Menor: " + controller.obtenerMenor());

        System.out.println("\nSaldo actual: " + controller.getSaldo());
        System.out.print("Desea depositar (1) o retirar (2): ");
        int opcion = sc.nextInt();

        System.out.print("Ingrese monto: ");
        double monto = sc.nextDouble();

        if (opcion == 1) {
            controller.depositar(monto);
            System.out.println("Depósito exitoso.");
        } else if (opcion == 2) {
            if (controller.retirar(monto)) {
                System.out.println("Retiro exitoso.");
            } else {
                System.out.println("Saldo insuficiente.");
            }
        }

        System.out.println("Saldo final: " + controller.getSaldo());
    }
}
