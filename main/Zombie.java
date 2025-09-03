package main;

public class Zombie extends Unidad {
    public Zombie() { super(1.0); }          // vida 1
    @Override 
    protected double danioBase() { return 1.0; }
}
