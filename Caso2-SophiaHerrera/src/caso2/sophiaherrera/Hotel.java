/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso2.sophiaherrera;

import javax.swing.JOptionPane;

/**
 *
 * @author fapis
 */
public class Hotel {
    public int pisos = 5;
    public int habitacionesPorPiso = 5;

    // Matriz de objetos Habitacion: filas = pisos, columnas = habitaciones por piso
    public Habitacion[][] habitaciones = new Habitacion[pisos][habitacionesPorPiso];

    public int variableHabitacionesTodos = 0;
    public int variableNumeroHabitacion = 0;
    public int variableUno = 20;

    // Arreglo de objetos Empleado
    public Empleado[] empleados = new Empleado[10];
    public int cantidadEmpleados = 0;

    // Precarga las habitaciones con los datos del enunciado
    public void precargarHabitaciones() {
        String[][] estados = {
            {"Libre", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Sucia"},
            {"Sucia", "Libre", "Libre", "Libre", "Sucia"},
            {"Ocupada", "Libre", "Libre", "Libre", "Sucia"},
            {"Libre", "Libre", "Libre", "Libre", "Sucia"}
        };

        String[][] tipos = {
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Doble", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"},
            {"Simple", "Doble", "Simple", "Doble", "Simple"}
        };

        int[][] precios = {
            {30, 30, 30, 30, 40},
            {40, 40, 40, 40, 40},
            {50, 60, 40, 30, 40},
            {50, 60, 40, 40, 40},
            {50, 60, 40, 40, 40}
        };

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                int numero = (i + 1) * 100 + (j + 1);
                habitaciones[i][j] = new Habitacion(numero, estados[i][j], tipos[i][j], precios[i][j]);
            }
        }

        calcularVariables();
    }

    // Calcula las variables solicitadas 
    public void calcularVariables() {
        variableHabitacionesTodos = 0;
        variableNumeroHabitacion = 0;

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                variableHabitacionesTodos = variableHabitacionesTodos + habitaciones[i][j].getPrecio();
                variableNumeroHabitacion = variableNumeroHabitacion + habitaciones[i][j].getNumero();
            }
        }
    }

    // Muestra todas las habitaciones del piso mas alto al mas bajo
    public void mostrarHabitaciones() {
        String salida = "HOTEL "
                + "\n(Número | Estado | Tipo | Precio)\n\n";

        for (int i = pisos - 1; i >= 0; i--) {
            salida = salida + "Piso " + (i + 1) + "\n";
            for (int j = 0; j < habitacionesPorPiso; j++) {
                salida = salida + "  " + habitaciones[i][j].mostrarInfo() + "\n";
            }
        }

        JOptionPane.showMessageDialog(null, salida);
    }

    // Busca una habitacion por su numero dentro de la matriz
    public Habitacion buscarHabitacion(int numeroBuscado) {
        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                if (habitaciones[i][j].getNumero() == numeroBuscado) {
                    return habitaciones[i][j];
                }
            }
        }
        return null;
    }

    // Modifica el estado, tipo o precio de una habitacion
    public void modificarHabitacion() {
        String lectura;
        int numero;
        int opcion;

        lectura = JOptionPane.showInputDialog("Digite el numero de habitacion a modificar:");
        numero = Integer.parseInt(lectura);

        Habitacion hab = buscarHabitacion(numero);

        if (hab == null) {
            JOptionPane.showMessageDialog(null, "La habitacion " + numero + " no existe.");
        } else {
            lectura = JOptionPane.showInputDialog(
                    "Habitacion: " + hab.mostrarInfo()
                    + "\n\n1.Cambiar estado \n2.Cambiar tipo \n3.Cambiar precio");
            opcion = Integer.parseInt(lectura);

            switch (opcion) {
                case 1:
                    lectura = JOptionPane.showInputDialog(
                            "Seleccione el nuevo estado:\n1.Libre \n2.Ocupada \n3.Sucia");
                    int opEstado = Integer.parseInt(lectura);

                    if (opEstado == 1) {
                        hab.setEstado("Libre");
                    } else if (opEstado == 2) {
                        hab.setEstado("Ocupada");
                    } else if (opEstado == 3) {
                        hab.setEstado("Sucia");
                    } else {
                        JOptionPane.showMessageDialog(null, "Estado invalido.");
                        return;
                    }
                    break;

                case 2:
                    String nuevoTipo = JOptionPane.showInputDialog("Digite el nuevo tipo (Simple, Doble, etc.):");
                    hab.setTipo(nuevoTipo);
                    break;

                case 3:
                    lectura = JOptionPane.showInputDialog("Digite el nuevo precio por noche:");
                    int nuevoPrecio = Integer.parseInt(lectura);

                    if (nuevoPrecio < 0) {
                        JOptionPane.showMessageDialog(null, "El precio no puede ser negativo.");
                        return;
                    }
                    hab.setPrecio(nuevoPrecio);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida.");
                    return;
            }

            calcularVariables();
            JOptionPane.showMessageDialog(null, "Habitacion actualizada:\n" + hab.mostrarInfo());
        }
    }

    // Cuenta habitaciones en base al estado indicado
    public int contarPorEstado(String estadoBuscado) {
        int cantidad = 0;

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                if (habitaciones[i][j].getEstado().equals(estadoBuscado)) {
                    cantidad = cantidad + 1;
                }
            }
        }

        return cantidad;
    }

    // Suma el precio de las habitaciones ocupadas
    public int calcularGanancia() {
        int ganancia = 0;

        for (int i = 0; i < pisos; i++) {
            for (int j = 0; j < habitacionesPorPiso; j++) {
                if (habitaciones[i][j].getEstado().equals("Ocupada")) {
                    ganancia = ganancia + habitaciones[i][j].getPrecio();
                }
            }
        }

        return ganancia;
    }

    // Calcula el porcentaje de una cantidad sobre el total
    public double calcularPorcentaje(int cantidad, int total) {
        double porcentaje = (cantidad * 100.0) / total;
        return porcentaje;
    }

    // Muestra el resumen del hotel
    public void mostrarResumen() {
        int totalHabitaciones = pisos * habitacionesPorPiso;
        int libres = contarPorEstado("Libre");
        int ocupadas = contarPorEstado("Ocupada");
        int sucias = contarPorEstado("Sucia");
        int ganancia = calcularGanancia();

        double pctLibres = calcularPorcentaje(libres, totalHabitaciones);
        double pctOcupadas = calcularPorcentaje(ocupadas, totalHabitaciones);
        double pctSucias = calcularPorcentaje(sucias, totalHabitaciones);

        JOptionPane.showMessageDialog(null,
                "RESUMEN DEL HOTEL\n\n"
                + "Libres: " + libres + " (" + pctLibres + "%)\n"
                + "Ocupadas: " + ocupadas + " (" + pctOcupadas + "%)\n"
                + "Sucias: " + sucias + " (" + pctSucias + "%)\n\n"
                + "Ganancia actual: $" + ganancia + "\n\n"
                + "variableHabitacionesTodos: " + variableHabitacionesTodos + "\n"
                + "variableNumeroHabitacion: " + variableNumeroHabitacion + "\n"
                + "variableUno: " + variableUno);
    }

    // Precarga algunos empleados en el arreglo
    public void precargarEmpleados() {
        empleados[0] = new Empleado(101010101, "Laura", "Mora Solis", "Recepcionista", 900);
        empleados[1] = new Empleado(202020202, "Carlos", "Rojas Vega", "Limpieza", 700);
        empleados[2] = new Empleado(303030303, "Ana", "Jimenez Prado", "Gerente", 1500);
        cantidadEmpleados = 3;
    }

    // Registra un nuevo empleado en el arreglo de objetos
    public void registrarEmpleado() {
        if (cantidadEmpleados >= empleados.length) {
            JOptionPane.showMessageDialog(null, "No hay espacio disponible para mas empleados.");
            return;
        }

        String lectura;
        int cedula;
        String nombre;
        String apellidos;
        String puesto;
        double salario;

        lectura = JOptionPane.showInputDialog("Digite la cedula:");
        cedula = Integer.parseInt(lectura);

        nombre = JOptionPane.showInputDialog("Digite el nombre:");
        apellidos = JOptionPane.showInputDialog("Digite los apellidos:");
        puesto = JOptionPane.showInputDialog("Digite el puesto:");

        lectura = JOptionPane.showInputDialog("Digite el salario bruto:");
        salario = Double.parseDouble(lectura);

        empleados[cantidadEmpleados] = new Empleado(cedula, nombre, apellidos, puesto, salario);
        cantidadEmpleados = cantidadEmpleados + 1;

        JOptionPane.showMessageDialog(null, "Empleado registrado correctamente.");
    }

    // Muestra todos los empleados registrados
    public void mostrarEmpleados() {
        String texto = "EMPLEADOS DEL HOTEL \n(Cédula | Nombre | Puesto | Salarios)\n\n";

        for (int x = 0; x < cantidadEmpleados; x++) {
            texto = texto + empleados[x].mostrarInfo() + "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }
}
