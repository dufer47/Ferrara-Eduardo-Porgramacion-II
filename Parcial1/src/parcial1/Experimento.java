package parcial1;

public class Experimento extends UnidadOperativa {

    private final int duracionDias;

    public Experimento(String nombre, String modulo, TipoAtmosfera tipoAtmosfera, int duracionDias) {
        super(nombre, modulo, tipoAtmosfera);
        this.duracionDias = duracionDias;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println(" Tipo: Experimento, Duracion ideal: " + duracionDias + " daas");
    }

    @Override
    public boolean puedeMoverse() {
        return false;
    }

    @Override
    public void mover(String nuevoModulo) {
        System.out.println(nombre + ": experimento fijo. No se mueve");
    }

    @Override
    public void replicar() {
        System.out.println(nombre + ": replicacion por protocolo experimental");
    }
}
