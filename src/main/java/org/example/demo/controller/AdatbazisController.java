package org.example.demo.controller;
import org.example.demo.repository.ElismeresRepository;
import org.example.demo.repository.KapottRepository;
import org.example.demo.repository.SzineszRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class AdatbazisController {
    private final SzineszRepository szineszRepository;
    private final ElismeresRepository elismeresRepository;
    private final KapottRepository kapottRepository;

    public AdatbazisController(SzineszRepository szineszRepository, ElismeresRepository elismeresRepository, KapottRepository kapottRepository) {
        this.szineszRepository = szineszRepository;
        this.elismeresRepository = elismeresRepository;
        this.kapottRepository = kapottRepository;
    }

    @GetMapping("/adatbazis")
    public String adatbazis(Model model) {
        model.addAttribute("szineszek", szineszRepository.findAll(Sort.by("valasztas", "nev")));
        model.addAttribute("elismeresek", elismeresRepository.findAll(Sort.by("megnevezes")));
        model.addAttribute("kapottak", kapottRepository.findAll(Sort.by("ev", "id")));
        return "adatbazis";
    }
}
