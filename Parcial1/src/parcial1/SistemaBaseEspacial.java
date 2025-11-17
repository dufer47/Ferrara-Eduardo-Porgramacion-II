package parcial1;

import java.util.ArrayList;
import java.util.List;

public class SistemaBaseEspacial {

    private List<UnidadOperativa> unidades;

    public SistemaBaseEspacial() {
        unidades = new ArrayList<>();
    }

    public void agregarUnidadOperativa(UnidadOperativa e) {
        for (UnidadOperativa u : unidades) {
            if (u.getNombre().equalsIgnoreCase(e.getNombre()) && u.getModulo().equalsIgnoreCase(e.getModulo())) {
                throw new IllegalArgumentException("Error: duplicado en modulo " + e.getModulo());
            }
        }
        unidades.add(e);
    }

    public void mostrarUnidades() {
        for (UnidadOperativa u : unidades) {
            u.mostrarDatos();
        }
    }

    public void moverUnidades() {
    System.out.println("Moviendo Unidades");
    for (UnidadOperativa u : unidades) {
        if (u.puedeMoverse()) {
            u.mover(u.getModulo() + "_NUEVO"); 
        } else {
            u.mover(null);
        }
    }
}

    public void realizarFuncionesBase() {
        for (UnidadOperativa u : unidades) {
            u.reabastecer();
            u.mantenerAtmosfera();
            u.replicar();
        }
    }

    public void filtrarPorTipoAtmosfera(TipoAtmosfera tipo) {
        for (UnidadOperativa u : unidades) {
            if (u.getTipoAtmosfera() == tipo) {
                u.mostrarDatos();
            }
        }
    }
}
