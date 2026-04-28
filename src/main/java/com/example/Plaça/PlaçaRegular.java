package com.example.Plaça;

import com.example.vehicles.Cotxe;
import com.example.vehicles.MidaVehicle;
import com.example.vehicles.Vehicle;

public class PlaçaRegular extends PlaçaAparcament{

    public PlaçaRegular(int numeroPlaça, Coordenada[] coordenadas) {
        super(numeroPlaça, coordenadas);
    }
     
    @Override
    public boolean compatible(Vehicle vehicle) {
        if (vehicle.getMidaVehicle() == MidaVehicle.PETIT || vehicle.getMidaVehicle() == MidaVehicle.MITJA) return true;
        return false;
    }
}
