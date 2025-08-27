/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miembrosequipoprogramacion;

/**
 *
 * @author umg
 */
import model.Miembro;
import model.Cargo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EquipoService {
    private final List<Miembro> miembros = new ArrayList<>();

    public void añadir(Miembro m) { miembros.add(m); }

    public Miembro eliminar(int indice) {
        if (indice < 0 || indice >= miembros.size()) return null;
        return miembros.remove(indice);
    }

    public boolean modificar(int indice, Miembro nuevo) {
        if (indice < 0 || indice >= miembros.size()) return false;
        miembros.set(indice, nuevo);
        return true;
    }

    public List<Miembro> listarTodos() { return new ArrayList<>(miembros); }

    public int total() { return miembros.size(); }

    public double mediaEdad() {
        if (miembros.isEmpty()) return 0;
        return miembros.stream().mapToInt(Miembro::getEdad).average().orElse(0);
    }

    public List<Miembro> buscarPorCargo(Cargo c) {
        return miembros.stream().filter(m -> m.getCargo() == c).collect(Collectors.toList());
    }
}