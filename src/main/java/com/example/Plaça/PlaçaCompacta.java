package com.example.Plaça;

import com.example.vehicles.MidaVehicle;
import com.example.vehicles.Vehicle;

public class PlaçaCompacta extends PlaçaAparcament{

    public PlaçaCompacta(int numeroPlaça, Coordenada[] coordenadas) {
        super(numeroPlaça, coordenadas);
    }

    @Override
    public boolean compatible(Vehicle vehicle) {
        if (vehicle.getMidaVehicle() == MidaVehicle.PETIT) return true;
        return false;
    }


    
}
