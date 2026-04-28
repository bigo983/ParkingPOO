package com.example.tickets;

import java.time.Duration;
import java.time.LocalDateTime;

import com.example.Plaça.PlacesParking;
import com.example.Plaça.PlaçaAparcament;
import com.example.vehicles.Vehicle;

public class Ticket {
    
    private int numero; 
    private Vehicle vehicle;
    private PlaçaAparcament plaça;
    private LocalDateTime entrada;
    private LocalDateTime sortida;

    static private int comptador = 1;

    public Ticket(Vehicle vehicle, PlaçaAparcament plaça){
        numero = comptador;
        entrada = LocalDateTime.now();
        comptador++;
        this.plaça = plaça;
        this.vehicle = vehicle;
    }

    
    public int getNumero() {
        return numero;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
    public PlaçaAparcament getPlaça() {
        return plaça;
    }
    public LocalDateTime getEntrada() {
        return entrada;
    }
    public LocalDateTime getSortida() {
        return sortida;
    }
    public void setSortida(LocalDateTime sortida) {
        this.sortida = sortida;

    }

    public long minuts(){
        Duration duration = Duration.between(entrada, sortida);
        return duration.toSeconds(); //   /60;
        
    }

    

}
