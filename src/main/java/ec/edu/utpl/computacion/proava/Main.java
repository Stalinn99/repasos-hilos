package ec.edu.utpl.computacion.proava;

import ec.edu.utpl.computacion.proava.controller.ServicioController;
import ec.edu.utpl.computacion.proava.model.Servicio;

public class Main {
    static void main() {
        ServicioController controller = new ServicioController();

        Servicio s1 = new Servicio("Corte de Cabello Caballero", "Corte clásico con tijera", 12.50, 30);
        Servicio s2 = new Servicio("Perfilado de Barba", "Uso de navaja y toalla caliente", 8.00, 20);
        Servicio s3 = new Servicio("Tinte de Cabello", "Aplicación de color y lavado", 25.00, 60);
        Servicio s4 = new Servicio("Limpieza Facial", "Exfoliación y mascarilla", 15.00, 40);

        controller.ejecutarInsercionAsincrona(s1);
        controller.ejecutarInsercionAsincrona(s2);
        controller.ejecutarInsercionAsincrona(s3);
        controller.ejecutarInsercionAsincrona(s4);

    }
}