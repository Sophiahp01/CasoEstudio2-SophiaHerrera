/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso2.sophiaherrera;

/**
 *
 * @author fapis
 */
public class Empleado {
    private int cedula;
    private String nombre;
    private String apellidos;
    private String puesto;
    private double salario; // Salario mensual bruto

    public Empleado(int cedula, String nombre, String apellidos, String puesto, double salario) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.salario = salario;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Aplica una deduccion del 9.34% sobre el salario bruto
    public double calcularSalarioNeto() {
        double deduccion = salario * 0.0934;
        return salario - deduccion;
    }

    public String mostrarInfo() {
        return cedula + " | " + nombre + " " + apellidos + " | " + puesto
                + " | Bruto: $" + salario
                + " | Neto: $" + calcularSalarioNeto();
    }
}
