package main;


public final class Escudo {
    private final double factor; 

    private Escudo(double factor) { this.factor = factor; }

    public static Escudo dePorcentaje(int porcentaje) {
        double p = Math.max(0, Math.min(100, porcentaje)); 
        return new Escudo(1.0 - p / 100.0);
    }

    public static Escudo sinReduccion() {
        return new Escudo(1.0);
    }

    double aplicar(double danioEntrante) {
        return danioEntrante * factor;
    }
}

