package com.example.vehicles;

public class Cotxe extends Vehicle{

    public Cotxe(String matricula) {
        this.matricula = matricula;
        this.midaVehicle = MidaVehicle.MITJA;
    }

    @Override
    public String toString() {
        return "Cotxe" + super.toString();
    }
}
