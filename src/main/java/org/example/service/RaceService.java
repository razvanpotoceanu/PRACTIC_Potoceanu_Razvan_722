package org.example.service;
import org.example.model.*;
import org.example.repository.GenericRepository;

import java.util.*;
import java.util.stream.Collectors;


public class RaceService {
    private final List<Fahrer> fahrers;
    private final List<RennenEreignis> rennenEreignis;
    private final List<Strafe>strafes;

    public RaceService(GenericRepository<Fahrer> f, GenericRepository<RennenEreignis> re, GenericRepository<Strafe> s){
        this.fahrers = f.load();
        this.rennenEreignis = re.load();
        this.strafes = s.load();
    }


    public List<Fahrer> getAllFahrers() {
        return fahrers;
    }
    public List<RennenEreignis> getAllRennenEreignis() {
        return rennenEreignis;
    }
    public List<Strafe> getAllStrafes() {
        return strafes;
    }

//    2. Filtern nach Team und Status
    public List<Fahrer> FilterNachTeamUndStatus(String t){
        return fahrers.stream()
                .filter(f -> Objects.equals(f.getTeam(), t) && f.getStatus() == FahrerStatus.ACTIVE)
                .collect(Collectors.toList());
    }


}
