package main;

public interface Atacante {
    void disparar(Daniable objetivo);
    void disparar(Daniable objetivo, double potencia); // sobrecarga 1
    void disparar(Arma arma, Daniable objetivo);       // sobrecarga 2 (parámetro interfaz)
}




