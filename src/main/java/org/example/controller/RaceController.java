package org.example.controller;

import org.example.model.Fahrer;
import org.example.model.RennenEreignis;
import org.example.model.Strafe;
import org.example.service.RaceService;

import java.util.List;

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
    }
}
