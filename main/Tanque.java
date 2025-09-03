package main;

public class Tanque extends Unidad {
    public Tanque() { super(2.0); }           // vida 2
    @Override
    protected double danioBase() { return 1.0; }
}
