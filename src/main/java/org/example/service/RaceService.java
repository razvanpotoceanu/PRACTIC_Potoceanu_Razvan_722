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

//    3. Sortieren Sie die Liste der Fahrer wie folgt:
//     absteigend(descresc) nach skillLevel
//     bei gleichem skillLevel aufsteigend(Cresc) nach name

    public List<Fahrer> SortierenFahrerSkillName(){
        return fahrers.stream()
                .sorted(Comparator.comparing(Fahrer::getSkillLevel).reversed()
                        .thenComparing(Fahrer::getName))
                        .collect(Collectors.toList());
    }

//5
    public int calculateComputedPoints(RennenEreignis e) {
        return switch (e.getTyp()) {
            case OVERTAKE -> e.getBasePoints() + 1;
            case FASTEST_LAP  -> e.getBasePoints() + 2 * (e.getLap() %3) ;
            case TRACK_LIMITS  -> e.getBasePoints() - 5;
            case COLLISION -> e.getBasePoints() - 10 - e.getLap();
            case PIT_STOP ->  e.getBasePoints() + 2;
        };
    }

}
