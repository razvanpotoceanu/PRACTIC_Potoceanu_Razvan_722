package org.example.controller;

import org.example.model.Fahrer;
import org.example.model.RennenEreignis;
import org.example.model.Strafe;
import org.example.service.RaceService;

import java.util.List;
import java.util.Scanner;

public class RaceController {
    private final RaceService raceService;

    public RaceController(RaceService rs) {
        this.raceService = rs;
    }


    public void run(){
        //task1

        List<Fahrer> fList = raceService.getAllFahrers();
        List<RennenEreignis>  rList = raceService.getAllRennenEreignis();
        List<Strafe>strList = raceService.getAllStrafes();

        System.out.println("Drivers loaded:" + fList.size());
        System.out.println("Races loaded:" + rList.size());
        System.out.println("Strafes loaded:" + strList.size());

        fList.forEach(System.out::println);


        //task2: filtrare
        Scanner sc = new Scanner(System.in);
        System.out.print("\nInput team: ");
        try{
            String team = sc.nextLine();
            raceService.FilterNachTeamUndStatus(team).forEach(System.out::println);
        }
        catch(Exception e){
            System.out.println("Invalid input");
        }
    }
}
