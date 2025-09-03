package test;

import main.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class CampoDeBatallaTest {

    @Test
    public void soldado_muere_en_un_disparo_sin_escudo() {
        Soldado s = new Soldado();
        new Tanque().disparar(s);
        assertFalse(s.estaVivo());
    }

    @Test
    public void tanque_muere_en_dos_disparos_sin_escudo() {
        Tanque t = new Tanque();
        Soldado s = new Soldado();
        s.disparar(t);
        s.disparar(t);
        assertFalse(t.estaVivo());
    }
    @Test 
    public void tanqueNuncaMuere(){
        Tanque t = new Tanque();
        Soldado s = new Soldado();
        t.equiparEscudo(Escudo.dePorcentaje(25));
        s.disparar(t);
        s.disparar(t);
        assertFalse(t.estaVivo());
    }

    @Test
    public void buque_muere_en_tres_disparos_sin_escudo() {
        Buque b = new Buque();
        Soldado s = new Soldado();
        s.disparar(b);
        s.disparar(b);
        s.disparar(b);
        assertFalse(b.estaVivo());
    }

    @Test
    public void escudo_50_hace_que_soldado_resista_dos_disparos() {
        Soldado s = new Soldado();
        s.equiparEscudo(Escudo.dePorcentaje(50)); // factor 0.5
        new Tanque().disparar(s);                 // vida 0.5
        assertTrue(s.estaVivo());
        new Tanque().disparar(s);                 // vida 0.0
        assertFalse(s.estaVivo());
    }

 
    @Test
    public void interfaz_arma_como_parametro() {
        Buque b = new Buque();
        Arma pistola = new Pistola();
        new Soldado().disparar(pistola, b);
        new Soldado().disparar(pistola, b);
        new Soldado().disparar(pistola, b);
        assertFalse(b.estaVivo());
    }

    @Test
    public void todos_son_atacantes_y_daniables() {
        Atacante a = new Tanque();
        Daniable d = new Soldado();
        a.disparar(d);
        assertFalse(d.estaVivo());
    }

    @Test
    public void chucknorrisNuncaMuere(){
        Chucknorris c = new Chucknorris();
        Soldado s = new Soldado();
        c.equiparEscudo(Escudo.dePorcentaje(100));
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        s.disparar(c);
        assertTrue(c.estaVivo());
    }
    @Test
    public void ZombieNuncaMuere(){
        Zombie z = new Zombie();
        Tanque t = new Tanque();
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        t.disparar(z);
        assertFalse(z.estaVivo());

    }




}



