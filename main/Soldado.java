package main;

public class Soldado extends Unidad {
    public Soldado() { super(1.0); }          // vida 1
    @Override 
    protected double danioBase() { return 100.00; }
}
