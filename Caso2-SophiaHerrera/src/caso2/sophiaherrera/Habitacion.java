/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso2.sophiaherrera;

/**
 *
 * @author fapis
 */
public class Habitacion {
    private int numero;
    private String estado; // Libre, Ocupada o Sucia
    private String tipo;   // Simple, Doble, VIP
    private int precio;    // Precio por noche

    public Habitacion(int numero, String estado, String tipo, int precio) {
        this.numero = numero;
        this.estado = estado;
        this.tipo = tipo;
        this.precio = precio;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String mostrarInfo() {
        return numero + " | " + estado + " | " + tipo + " | $" + precio;
    }
}
