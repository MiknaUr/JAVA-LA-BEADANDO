package org.example.demo.controller;
import org.example.demo.entity.Kapott;
import org.example.demo.entity.Szinesz;
import org.example.demo.repository.KapottRepository;
import org.example.demo.repository.SzineszRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
@Controller
public class DiagramController {
    private final SzineszRepository szineszRepository;
    private final KapottRepository kapottRepository;

    public DiagramController(SzineszRepository szineszRepository, KapottRepository kapottRepository) {
        this.szineszRepository = szineszRepository;
        this.kapottRepository = kapottRepository;
    }

    @GetMapping("/diagram")
    public String diagram(Model model) {
        Map<String, Integer> darabszam = new LinkedHashMap<>();
        for (Szinesz szinesz : szineszRepository.findAll(Sort.by("nev"))) {
            darabszam.put(szinesz.getNev(), 0);
        }
        for (Kapott kapott : kapottRepository.findAll()) {
            darabszam.merge(kapott.getSzinesz().getNev(), 1, Integer::sum);
        }
        List<Map.Entry<String, Integer>> sorok = new ArrayList<>(darabszam.entrySet());
        sorok.sort((a, b) -> b.getValue() - a.getValue());
        List<String> nevek = new ArrayList<>();
        List<Integer> ertekek = new ArrayList<>();
        for (Map.Entry<String, Integer> sor : sorok) {
            nevek.add(sor.getKey());
            ertekek.add(sor.getValue());
        }
        model.addAttribute("nevek", nevek);
        model.addAttribute("ertekek", ertekek);
        model.addAttribute("osszes", kapottRepository.count());
        return "diagram";
    }
}
