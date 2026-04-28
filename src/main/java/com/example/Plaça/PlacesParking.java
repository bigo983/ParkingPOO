package com.example.Plaça;

import java.time.LocalDateTime;
import java.util.ArrayList;

import com.example.tickets.Ticket;
import com.example.vehicles.Vehicle;

public class PlacesParking {
    

    private ArrayList<PlaçaAparcament> places = new ArrayList<>();

    private ArrayList<Ticket> tickets = new ArrayList<>();

    final static public double PREU_MINUT = 2.0;

    public PlacesParking() {
        // Se deja la lista inicializada para evitar null en los recorridos.
    }

    public PlacesParking(ArrayList<PlaçaAparcament> places) {
        // Se asigna la lista externa para que aparcar() itere sobre las plazas reales.
        this.tickets = new ArrayList<>();
        this.places = places;
    }
    
    public void mostrarTotal(ArrayList<PlaçaAparcament> places){
        places.forEach(System.out::println);
    }

    public Ticket aparcar(Vehicle vehicle){
        for (PlaçaAparcament plaça : places) {
            if (!plaça.isOcupat() && plaça.compatible(vehicle)) {
                if (plaça.aparcar(vehicle)){
                    Ticket ticket = new Ticket(vehicle, plaça);
                    tickets.add(ticket);
                    return ticket;
                } 
            }
        }
        return null;
    }

    public Ticket getTicket(int numero){
        if (numero < 0 || numero >= tickets.size()) {
            throw new IllegalArgumentException("Ticket incorrecte");
        }
        for (Ticket t : tickets) {
            if (t.getNumero() == numero)return t;
        }
        return null;
    }

    public double desaparcar(Ticket ticket){
        if (!tickets.remove(ticket)) {
            throw new IllegalArgumentException("Ticket incorrecte");
        }
        ticket.getPlaça().desaparcar();
        ticket.setSortida(LocalDateTime.now());

        double preu = ticket.minuts() * PREU_MINUT;
        return preu;
        
        // for (PlaçaAparcament plaça : places) {
        //     if (plaça.isOcupat() && plaça.getVechicleAparcat().equals(ticket.getVehicle())) {
        //         plaça.desaparcar();
        //         return true;
        //     }
        // }
    }
}
