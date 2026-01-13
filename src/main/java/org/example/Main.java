package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.controller.RaceController;
import org.example.model.Fahrer;
import org.example.model.RennenEreignis;
import org.example.model.Strafe;
import org.example.repository.GenericRepository;
import org.example.service.RaceService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        GenericRepository<Fahrer> fa = new GenericRepository<>("drivers.json", new TypeReference<>(){});
        GenericRepository<RennenEreignis> re = new GenericRepository<>("events.json", new TypeReference<>(){});
        GenericRepository<Strafe> s = new GenericRepository<>("penalties.json", new TypeReference<>(){});

        RaceService service = new RaceService(fa, re, s);

        new RaceController(service).run();
    }
}
