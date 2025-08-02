/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clinica;

/**
 *
 * @author ANGEL
 */
import java.util.*;

public class Clinica {
    public static void main(String[] args) {
        PriorityQueue<Paciente> cola = new PriorityQueue<>();
        HashSet<String> nombres = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        boolean seguir = true;

        while (seguir) {
            System.out.println("\n  Menu Clinica ");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Mostrar proximo paciente");
            System.out.println("3. Atender paciente");
            System.out.println("4. Listar pacientes pendientes");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Nombre del paciente: ");
                    String nombre = sc.nextLine();

                    if (nombres.contains(nombre.toLowerCase())) {
                        System.out.println(" Este paciente ya está en la lista.");
                        break;
                    }

                    System.out.print("Urgencia (1 a 5): ");
                    int urgencia;
                    try {
                        urgencia = Integer.parseInt(sc.nextLine());
                        if (urgencia < 1 || urgencia > 5) {
                            System.out.println("️ Urgencia debe ser entre 1 y 5.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(" Ingresa un número válido.");
                        break;
                    }

                    Paciente nuevo = new Paciente(nombre, urgencia);
                    cola.add(nuevo);
                    nombres.add(nombre.toLowerCase());
                    System.out.println(" Paciente agregado.");
                    break;

                case "2":
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes en la lista.");
                    } else {
                        System.out.println("Proximo paciente: " + cola.peek());
                    }
                    break;

                case "3":
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes para atender.");
                    } else {
                        Paciente atendido = cola.poll();
                        nombres.remove(atendido.getNombre().toLowerCase());
                        System.out.println("Atendiendo a: " + atendido);
                    }
                    break;

                case "4":
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes pendientes.");
                    } else {
                        System.out.println("Pacientes pendientes:");
                        for (Paciente p : cola) {
                            System.out.println(p);
                        }
                    }
                    break;

                case "5":
                    seguir = false;
                    System.out.println("Cerrando programa. ¡Cuídate!");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }
        }

        sc.close();
    }
}

