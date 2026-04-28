package com.example.vehicles;

import java.util.Objects;

public abstract class Vehicle {
    
    protected String matricula;
    protected MidaVehicle midaVehicle;


    // Getters
    public String getMatricula() {
        return matricula;
    }
    public MidaVehicle getMidaVehicle() {
        return midaVehicle;
    }
    @Override
    public String toString() {
        return "Vehicle [matricula=" + matricula + ", midaVehicle=" + midaVehicle + "]";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        final Vehicle other = (Vehicle) obj;
        return Objects.equals(this.matricula, other.matricula);
    }





}
