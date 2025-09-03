package main;

final class Vida {
    private double valor;

    Vida(double inicial) {
        this.valor = inicial; // subclases pasan 1, 2 o 3
    }

    void reducir(double danio) {
       
        if (danio <= 0) return; // Ingnora daños negativos
        this.valor -= danio;
    }

    boolean sigueVivo() {
        return valor > 0.0;
    }
}

