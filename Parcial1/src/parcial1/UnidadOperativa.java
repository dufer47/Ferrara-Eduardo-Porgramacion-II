package parcial1;

public abstract class UnidadOperativa {

    protected String nombre;
    protected String modulo;
    protected TipoAtmosfera tipoAtmosfera;

    public UnidadOperativa(String nombre, String modulo, TipoAtmosfera tipoAtmosfera) {
        this.nombre = nombre;
        this.modulo = modulo;
        this.tipoAtmosfera = tipoAtmosfera;
    }

    public String getNombre() {
        return nombre;
    }

    public String getModulo() {
        return modulo;
    }

    public TipoAtmosfera getTipoAtmosfera() {
        return tipoAtmosfera;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + ", Modulo: " + modulo + ", Atmosfera: " + tipoAtmosfera);
    }

    public void reabastecer() {
        System.out.println(nombre + ": reabasteciendo...");
    }

    public void mantenerAtmosfera() {
        System.out.println(nombre + ": manteniendo condiciones de la atmósfera (" + tipoAtmosfera + ")...");
    }

    public void replicar() {
        System.out.println(nombre + ": replicando protocolo...");
    }

    public boolean puedeMoverse() {
        return false;
    }

    public void mover(String nuevoModulo) {
        System.out.println(nombre + ": no puede moverse desde " + modulo);
    }
}
