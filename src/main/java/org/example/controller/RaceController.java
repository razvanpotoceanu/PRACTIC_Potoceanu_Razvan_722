package org.example.controller;

import org.example.model.Fahrer;
import org.example.model.RennenEreignis;
import org.example.model.Strafe;
import org.example.service.RaceService;

import java.io.File;
import java.io.PrintWriter;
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

        //task3 si 4(scriere)

        List<Fahrer> sorted = raceService.SortierenFahrerSkillName();
        raceService.SortierenFahrerSkillName().forEach(System.out::println);
        try (PrintWriter pw = new PrintWriter(new File("drivers_sorted.txt"))) {
            sorted.forEach(pw::println);
            System.out.println("\n[System] drivers_sorted.txt has been generated.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        //5

        System.out.println("\nCalculated points for first 5 events:");
        rList.stream().limit(5).forEach(re -> {
            System.out.println("Event " + re.getId() + " -> raw=" + re.getBasePoints() +
                    " -> computed=" + raceService.calculateComputedPoints(re));
        });
    }
}
