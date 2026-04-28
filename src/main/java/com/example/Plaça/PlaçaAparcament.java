package com.example.Plaça;

import java.util.Arrays;

import com.example.vehicles.Vehicle;

public abstract class PlaçaAparcament {

    protected int numeroPlaça;
    protected Vehicle vechicleAparcat;
    protected Coordenada coordenada[];

    public PlaçaAparcament(int numeroPlaça,Coordenada[] coordenadas){
        this.numeroPlaça = numeroPlaça;
        this.coordenada = coordenadas;
        this.vechicleAparcat = null;
    }
    public void desaparcar(){
        this.vechicleAparcat = null;
    }
    public abstract boolean compatible(Vehicle vehicle);

    public boolean aparcar(Vehicle vehicle){
        if (vehicle == null) throw new IllegalArgumentException("Vehicle incorrecte");
        if (!this.compatible(vehicle)) throw new IllegalStateException("La plaça no es compatible");
        if (isOcupat()) throw new IllegalArgumentException("Plaça ocupada");
        this.vechicleAparcat = vehicle;
        return true;
    }

    public int getNumeroPlaça() {
        return numeroPlaça;
    }

    public boolean isOcupat(){
        return this.vechicleAparcat!=null;
    }
    public Vehicle getVechicleAparcat() {
        return vechicleAparcat;
    }
    public Coordenada[] getCoordenada() {
        return coordenada;
    }



    
    @Override
    public String toString() {
        if (!isOcupat()) {
            return "Lliure";
        }
        // String vehicleInfo = "matricula " + vechicleAparcat.getMatricula() + ", mida " + vechicleAparcat.getMidaVehicle();
        // return "PlaçaAparcament " +
        //          "Ocupada" + " Numero plaça " + numeroPlaça +
        //     " Vehicle aparcat " + vehicleInfo + ", coordenadas " + Arrays.toString(coordenada);
        return "Ocupada";
    }

    
}
