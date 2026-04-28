package com.example.vehicles;

public class Camio extends Vehicle{

    public Camio(String matricula) {
        this.matricula = matricula;
        this.midaVehicle = MidaVehicle.GRAN;
    }

    @Override
    public String toString() {
        return "Camio" + super.toString();
    }
    
}
