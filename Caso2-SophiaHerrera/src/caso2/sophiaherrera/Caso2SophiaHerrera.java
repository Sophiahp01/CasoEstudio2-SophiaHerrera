/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso2.sophiaherrera;

import javax.swing.JOptionPane;

/**
 *
 * @author fapis
 */
public class Caso2SophiaHerrera {

    /**
     * Main
     */
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        hotel.precargarHabitaciones();
        hotel.precargarEmpleados();

        String lectura;
        int opcion;

        do {
            lectura = JOptionPane.showInputDialog(
                    "HOTEL \n\n"
                    + "1. Ver habitaciones\n"
                    + "2. Modificar habitación\n"
                    + "3. Resumen del hotel\n"
                    + "4. Ver empleados\n"
                    + "5. Registrar empleado\n"
                    + "6. Salir");

            opcion = Integer.parseInt(lectura);

            switch (opcion) {
                case 1:
                    hotel.mostrarHabitaciones();
                    break;
                case 2:
                    hotel.modificarHabitacion();
                    break;
                case 3:
                    hotel.mostrarResumen();
                    break;
                case 4:
                    hotel.mostrarEmpleados();
                    break;
                case 5:
                    hotel.registrarEmpleado();
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema... \n"
                            + "Hasta la proxima");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida.");
            }
        } while (opcion != 6);
    }
    
}
