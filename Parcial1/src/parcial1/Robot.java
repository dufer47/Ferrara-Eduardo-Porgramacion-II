package parcial1;

public class Robot extends UnidadOperativa {

    private final int autonomia;

    public Robot(String nombre, String modulo, TipoAtmosfera tipoAtmosfera, int autonomia) {
        super(nombre, modulo, tipoAtmosfera);
        this.autonomia = autonomia;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println(" Tipo: Robot, Autonomia: " + autonomia + " horas");
    }

    @Override
    public boolean puedeMoverse() {
        return true;
    }

    @Override
    public void mover(String nuevoModulo) {
        System.out.println(nombre + ": desplazandose de " + modulo + " a " + nuevoModulo + " (Robot)");
        this.modulo = nuevoModulo;
    }

    @Override
    public void reabastecer() {
        System.out.println(nombre + ": recargando baterias (Robot)");
    }
}
