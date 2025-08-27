/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miembrosequipoprogramacion;

/**
 *
 * @author umg
 */
public class Miembro {
    private String nombre;
    private int edad;
    private Cargo cargo;

    public Miembro(String nombre, int edad, Cargo cargo) {
        this.nombre = nombre;
        this.edad = edad;
        this.cargo = cargo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }

    @Override
    public String toString() {
        return String.format("%s | %d años | %s", nombre, edad, cargo);
    }
}