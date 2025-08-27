/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miembrosequipoprogramacion;

/**
 *
 * @author umg
 */
public enum Cargo {
    PROGRAMADOR_JUNIOR,
    PROGRAMADOR_SENIOR,
    ANALISTA;

    public static Cargo fromString(String s) {
        if (s == null) return null;
        s = s.trim().toUpperCase().replace(' ', '_');
        switch (s) {
            case "JUNIOR", "PROGRAMADOR_JUNIOR", "PROGRAMADORJUNIOR": return PROGRAMADOR_JUNIOR;
            case "SENIOR", "PROGRAMADOR_SENIOR", "PROGRAMADORSENIOR": return PROGRAMADOR_SENIOR;
            case "ANALISTA": return ANALISTA;
            default: return null;
        }
    }
}