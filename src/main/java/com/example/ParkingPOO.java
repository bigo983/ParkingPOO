package com.example;

import java.util.ArrayList;
import java.util.Scanner;

import com.example.Plaça.Coordenada;
import com.example.Plaça.PlacesParking;
import com.example.Plaça.PlaçaAparcament;
import com.example.Plaça.PlaçaCompacta;
import com.example.Plaça.PlaçaRegular;
import com.example.tickets.Ticket;
import com.example.vehicles.Camio;
import com.example.vehicles.Cotxe;
import com.example.vehicles.Motocicleta;
import com.example.vehicles.Vehicle;

public class ParkingPOO {
    
    public static void main(String[] args) throws Exception{
        Scanner teclat = new Scanner(System.in);
        // //Vehicle y = new Vehicle();
        // Motocicleta m = new Motocicleta("1111-AA");
        // System.out.println(m.getMidaVehicle());
        // Cotxe c = new Cotxe("1112-AA");
        // Camio ca = new Camio("1113-AA");

        // Coordenada[] coordenades = {
        //     new Coordenada(0, 0),
        //     new Coordenada(2, 0),
        //     new Coordenada(2, 1),
        //     new Coordenada(0, 1)
        // };


        // ArrayList<PlaçaAparcament> places = new ArrayList<>();
        // places.add(new PlaçaRegular(1, coordenades));
        // places.add(new PlaçaRegular(2, coordenades));
        // places.add(new PlaçaRegular(3, coordenades));
        // places.add(new PlaçaRegular(4, coordenades));
        // places.add(new PlaçaRegular(5, coordenades));
        // places.add(new PlaçaRegular(6, coordenades));
        // places.add(new PlaçaRegular(7, coordenades));
        // places.add(new PlaçaRegular(8, coordenades));
        // places.add(new PlaçaRegular(9, coordenades));
        // places.add(new PlaçaRegular(10, coordenades));

        // PlacesParking placesParking = new PlacesParking(places);
        // placesParking.mostrarTotal(places);
        // Ticket ticket1 = placesParking.aparcar(ca);
        // Ticket ticket2 = placesParking.aparcar(m);
        // Ticket ticket3 = placesParking.aparcar(c);
        // placesParking.mostrarTotal(places);
        // Thread.sleep(4000);
        // double preu = placesParking.desaparcar(ticket2);
        // placesParking.mostrarTotal(places);



        // System.out.println("Prova equivalencia d'objectes sen mateixa matricula");
        // Motocicleta m2 = new Motocicleta("1111-AA");
        // System.out.println("Has de pagar: " + preu);
        // placesParking.mostrarTotal(places);

        Coordenada[] coordenades = {new Coordenada(0, 0), new Coordenada(1, 0), new Coordenada(1, 5),new Coordenada(2, 4),new Coordenada(1, 9),new Coordenada(3, 1),new Coordenada(1, 10), new Coordenada(4, 1),new Coordenada(4, 2), new Coordenada(4, 1)};

        ArrayList<PlaçaAparcament> places = new ArrayList<>();
        for (int i = 0; i <= 5 ; i++) places.add(new PlaçaRegular(i, coordenades));
        for (int i = 0; i <= 10 ; i++) places.add(new PlaçaCompacta(i, coordenades));

        PlacesParking placesParking = new PlacesParking(places);

        while (true) {
            int opcio;
            System.out.println("Que vols fer?");
            System.out.println("1-Aparcar 2-Desaparcar 3-Mostrar 4-Salir");
            opcio = teclat.nextInt();

            switch (opcio) {
                case 1:
                    System.out.println("Quina es la teva matricula");
                    String matriculaClient = teclat.next();
                    System.out.println("Quin tipus de vehicle tens? 1-Cotxe 2-Moto 3-Camio");
                    int tipusVehicle = teclat.nextInt();
                    switch (tipusVehicle) {
                        case 1:
                            Cotxe c = new Cotxe(matriculaClient);
                            Ticket ticketc = placesParking.aparcar(c);
                            if (ticketc == null) {
                                System.out.println("Error: No hi ha cap plaça disponible");
                            } else {
                                System.out.println("El teu ticket ID es " + ticketc.getNumero());
                            }
                            break;
                        case 2:
                            Motocicleta m = new Motocicleta(matriculaClient);
                            Ticket ticketm = placesParking.aparcar(m);
                            if (ticketm == null) {
                                System.out.println("Error: No hi ha cap plaça disponible");
                            } else {
                                System.out.println("El teu ticket ID es " + ticketm.getNumero());
                            }
                        break;
                        case 3:
                            Camio ca = new Camio(matriculaClient);
                            Ticket ticketca = placesParking.aparcar(ca);
                            if (ticketca == null) {
                                System.out.println("Error: No hi ha cap plaça disponible");
                            } else {
                                System.out.println("El teu ticket ID es " + ticketca.getNumero());
                            }
                        break;
                        default:
                            break;
                    }
                    break;
                case 2:
                        System.out.println("quin es el teu ID ticket? ");
                        int IdTicket = teclat.nextInt();
                        try {
                            double preu = placesParking.desaparcar(placesParking.getTicket(IdTicket-1));
                            System.out.println("El preu es: " + preu);
                            
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                            // TODO: handle exception
                        }
                        
                break;

                case 3:
                    placesParking.mostrarTotal(places);
                 break;
                case 4:
                    return;
                default:
                    break;
            }
        }

    }
}
