package main;


public abstract class Unidad implements Atacante, Daniable {
    private final Vida vida;      
    private Escudo escudo;         
    

    protected Unidad(double vidaInicial) {
        this.vida = new Vida(vidaInicial);
        this.escudo = Escudo.sinReduccion(); 
    }

    public void equiparEscudo(Escudo nuevo) {
   
    this.escudo =java.util.Optional.ofNullable(nuevo).orElse(Escudo.sinReduccion());
}

    
    @Override
    public final void recibirDanio(double danio) {
        vida.reducir(escudo.aplicar(danio)); // sin if
    }

    @Override
    public final boolean estaVivo() {
        return vida.sigueVivo();
    }

    // --- Atacante (sobrecargas) ---
    @Override
    public final void disparar(Daniable objetivo) {
        objetivo.recibirDanio(danioBase());
    }

    @Override
    public final void disparar(Arma arma, Daniable objetivo) {
        objetivo.recibirDanio(arma.danioBase());
    }

    // Parte abstracta: cada subclase define su daño base
    protected abstract double danioBase();
}
