package com.example.Plaça;

import com.example.vehicles.MidaVehicle;
import com.example.vehicles.Vehicle;

public class PlaçaGran extends PlaçaAparcament{

    public PlaçaGran(int numeroPlaça, Coordenada[] coordenadas) {
        super(numeroPlaça, coordenadas);
    }
        @Override
    public boolean compatible(Vehicle vehicle) {
        return true;
    }
}
