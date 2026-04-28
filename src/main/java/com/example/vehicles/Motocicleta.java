package com.example.vehicles;

public class Motocicleta extends Vehicle {

    public Motocicleta(String matricula) {
        this.matricula = matricula;
        this.midaVehicle = MidaVehicle.PETIT;
    }

    @Override
    public String toString() {
        return "Motocicleta" + super.toString();
    }
}
