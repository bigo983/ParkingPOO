package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import com.example.Plaça.Coordenada;
import com.example.Plaça.PlaçaAparcament;
import com.example.Plaça.PlaçaCompacta;
import com.example.Plaça.PlaçaRegular;
import com.example.vehicles.Camio;
import com.example.vehicles.Cotxe;
import com.example.vehicles.Motocicleta;
import com.example.vehicles.Vehicle;

class PlaçaAparcamentTest {

    private Coordenada[] coords() {
        return new Coordenada[] { new Coordenada(0, 0), new Coordenada(1, 0), new Coordenada(1, 1) };
    }

    @Test
    void T1_aparcar_vehicle_compatible() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());
        Vehicle vehicle = new Cotxe("1111-AA");

        boolean aparcat = plaça.aparcar(vehicle);

        assertTrue(aparcat);
        assertTrue(plaça.isOcupat());
        // Es comprova que el vehicle emmagatzemat és exactament el mateix objecte passat a aparcar.
        assertEquals(vehicle, plaça.getVechicleAparcat());
    }

    @Test
    void T2_aparcar_null_llenca_excepcio() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());

        // Cas límit: aparcar(null) ha de fallar amb el missatge exacte de validació.
        RuntimeException ex = assertThrows(IllegalArgumentException.class, () -> plaça.aparcar(null));
        assertEquals("Vehicle incorrecte", ex.getMessage());
    }

    @Test
    void T3_aparcar_vehicle_no_compatible() {
        PlaçaAparcament plaça = new PlaçaCompacta(1, coords());
        Vehicle vehicle = new Cotxe("2222-BB");

        // La compatibilitat depèn del tipus de plaça, no de l'estat (és lliure però incompatible).
        RuntimeException ex = assertThrows(IllegalStateException.class, () -> plaça.aparcar(vehicle));
        assertEquals("La plaça no es compatible", ex.getMessage());
    }

    @Test
    void T4_aparcar_en_placa_ocupada() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());
        Vehicle vehicle1 = new Motocicleta("3333-CC");
        Vehicle vehicle2 = new Motocicleta("4444-DD");

        assertTrue(plaça.aparcar(vehicle1));
        // Tot i que el segon vehicle també és compatible, ha de fallar per estar ocupada.
        RuntimeException ex = assertThrows(IllegalArgumentException.class, () -> plaça.aparcar(vehicle2));
        assertEquals("Plaça ocupada", ex.getMessage());
    }

    @Test
    void T5_desaparcar_i_tornar_aparcar() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());
        Vehicle vehicle = new Motocicleta("5555-EE");

        assertTrue(plaça.aparcar(vehicle));
        plaça.desaparcar();

        // Després de desaparcar, la plaça ha d'acceptar de nou un vehicle compatible.
        assertTrue(plaça.aparcar(vehicle));
        assertTrue(plaça.isOcupat());
    }

    @Test
    void T6_aparcar_dos_cops_mateix_vehicle() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());
        Vehicle vehicle = new Motocicleta("6666-FF");

        assertTrue(plaça.aparcar(vehicle));
        // El problema no és la identitat del vehicle, sinó que la plaça ja està ocupada.
        RuntimeException ex = assertThrows(IllegalArgumentException.class, () -> plaça.aparcar(vehicle));
        assertEquals("Plaça ocupada", ex.getMessage());
    }

    @Test
    void T7_vehicle_gran_no_compatible() {
        PlaçaAparcament plaça = new PlaçaRegular(1, coords());
        Vehicle vehicle = new Camio("7777-GG");

        // Un camió és massa gran per a una plaça regular: es valida la incompatibilitat.
        RuntimeException ex = assertThrows(IllegalStateException.class, () -> plaça.aparcar(vehicle));
        assertEquals("La plaça no es compatible", ex.getMessage());
    }
}
