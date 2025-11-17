package parcial1;

public class Astronauta extends UnidadOperativa {

    private final int maxEVA;

    public Astronauta(String nombre, String modulo, TipoAtmosfera tipoAtmosfera, int maxEVA) {
        super(nombre, modulo, tipoAtmosfera);
        this.maxEVA = maxEVA;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println(" Tipo: Astronauta, Max EVA: " + maxEVA + " horas");
    }

    @Override
    public boolean puedeMoverse() {
        return true;
    }

    @Override
    public void mover(String nuevoModulo) {
        System.out.println(nombre + ": moviendose de " + modulo + " a " + nuevoModulo + " (Astronauta)");
        this.modulo = nuevoModulo;
    }

    @Override
    public void reabastecer() {
        System.out.println(nombre + ": reabasteciendo equipo y consumibles (Astronauta)");
    }
}
