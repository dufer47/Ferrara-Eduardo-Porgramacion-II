package parcial1;

public class Parcial1 {

    public static void main(String[] args) {
        SistemaBaseEspacial sistema = new SistemaBaseEspacial();

        sistema.agregarUnidadOperativa(new Astronauta("Jose", "M1", TipoAtmosfera.PRESURIZADA, 6));
        sistema.agregarUnidadOperativa(new Robot("AB12", "M2", TipoAtmosfera.VACIO, 24));
        // sistema.agregarUnidadOperativa(new Robot("AB12", "M2", TipoAtmosfera.VACIO, 24));
        sistema.agregarUnidadOperativa(new Experimento("Experimento 1", "M1", TipoAtmosfera.PRESURIZADA, 10));
        // sistema.agregarUnidadOperativa(new Experimento("Experimento 1", "M1", TipoAtmosfera.PRESURIZADA, 10));

        sistema.mostrarUnidades();
        sistema.moverUnidades();
        sistema.realizarFuncionesBase();
        sistema.filtrarPorTipoAtmosfera(TipoAtmosfera.PRESURIZADA);

    }

}
