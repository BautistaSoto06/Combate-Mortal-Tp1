package main;

final class Vida {
    private double valor;

    Vida(double inicial) {
        this.valor = inicial; // subclases pasan 1, 2 o 3
    }

    void reducir(double danio) {
        // ÚNICO if: ignora daños nulos/negativos para evitar sumar vida por error
        if (danio <= 0) return;
        this.valor -= danio;
    }

    boolean sigueVivo() {
        return valor > 0.0;
    }
}

