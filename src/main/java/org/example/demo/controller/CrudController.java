package org.example.demo.controller;
import org.example.demo.entity.Szinesz;
import org.example.demo.repository.KapottRepository;
import org.example.demo.repository.SzineszRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Controller
public class CrudController {
    private final SzineszRepository szineszRepository;
    private final KapottRepository kapottRepository;

    public CrudController(SzineszRepository szineszRepository, KapottRepository kapottRepository) {
        this.szineszRepository = szineszRepository;
        this.kapottRepository = kapottRepository;
    }

    @GetMapping("/crud")
    public String lista(Model model) {
        model.addAttribute("szineszek", szineszRepository.findAll(Sort.by("valasztas", "nev")));
        return "crud";
    }

    @GetMapping("/crud/uj")
    public String ujUrlap(Model model) {
        model.addAttribute("szinesz", new Szinesz());
        model.addAttribute("cim", "Új színész felvétele");
        model.addAttribute("muvelet", "/crud/uj");
        return "crud-urlap";
    }

    @PostMapping("/crud/uj")
    public String ujMentes(@ModelAttribute Szinesz szinesz, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        List<String> hibak = ellenoriz(szinesz, bindingResult);
        if (!hibak.isEmpty()) {
            model.addAttribute("hibak", hibak);
            model.addAttribute("cim", "Új színész felvétele");
            model.addAttribute("muvelet", "/crud/uj");
            return "crud-urlap";
        }
        szinesz.setId(null);
        szineszRepository.save(szinesz);
        redirectAttributes.addFlashAttribute("uzenet", szinesz.getNev() + " adatait sikeresen elmentettük.");
        return "redirect:/crud";
    }

    @GetMapping("/crud/szerkeszt/{id}")
    public String szerkesztUrlap(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Szinesz> szinesz = szineszRepository.findById(id);
        if (szinesz.isEmpty()) {
            redirectAttributes.addFlashAttribute("uzenet", "A keresett színész nem található.");
            return "redirect:/crud";
        }
        model.addAttribute("szinesz", szinesz.get());
        model.addAttribute("cim", "Színész adatainak módosítása");
        model.addAttribute("muvelet", "/crud/szerkeszt/" + id);
        return "crud-urlap";
    }

    @PostMapping("/crud/szerkeszt/{id}")
    public String szerkesztMentes(@PathVariable Integer id, @ModelAttribute Szinesz szinesz, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (!szineszRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("uzenet", "A keresett színész nem található.");
            return "redirect:/crud";
        }
        List<String> hibak = ellenoriz(szinesz, bindingResult);
        if (!hibak.isEmpty()) {
            model.addAttribute("hibak", hibak);
            model.addAttribute("cim", "Színész adatainak módosítása");
            model.addAttribute("muvelet", "/crud/szerkeszt/" + id);
            return "crud-urlap";
        }
        szinesz.setId(id);
        szineszRepository.save(szinesz);
        redirectAttributes.addFlashAttribute("uzenet", szinesz.getNev() + " adatait sikeresen módosítottuk.");
        return "redirect:/crud";
    }

    @Transactional
    @PostMapping("/crud/torol/{id}")
    public String torol(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        Optional<Szinesz> szinesz = szineszRepository.findById(id);
        if (szinesz.isEmpty()) {
            redirectAttributes.addFlashAttribute("uzenet", "A keresett színész nem található.");
            return "redirect:/crud";
        }
        kapottRepository.deleteBySzinesz(szinesz.get());
        szineszRepository.delete(szinesz.get());
        redirectAttributes.addFlashAttribute("uzenet", szinesz.get().getNev() + " adatait és elismeréseit töröltük.");
        return "redirect:/crud";
    }

    private List<String> ellenoriz(Szinesz szinesz, BindingResult bindingResult) {
        List<String> hibak = new ArrayList<>();
        if (bindingResult.hasFieldErrors("valasztas") || bindingResult.hasFieldErrors("szuletett") || bindingResult.hasFieldErrors("elhunyt")) {
            hibak.add("A dátumokat éééé-hh-nn formában adja meg.");
            return hibak;
        }
        szinesz.setNev(tisztit(szinesz.getNev()));
        szinesz.setSzuletesinev(tisztit(szinesz.getSzuletesinev()));
        szinesz.setSzuletesihely(tisztit(szinesz.getSzuletesihely()));
        szinesz.setHalalozasihely(tisztit(szinesz.getHalalozasihely()));
        LocalDate ma = LocalDate.now();
        if (szinesz.getNev() == null) {
            hibak.add("A név megadása kötelező.");
        } else if (szinesz.getNev().length() > 100) {
            hibak.add("A név legfeljebb 100 karakter lehet.");
        }
        if (szinesz.getSzuletesinev() != null && szinesz.getSzuletesinev().length() > 100) {
            hibak.add("A születési név legfeljebb 100 karakter lehet.");
        }
        if (szinesz.getSzuletesihely() == null) {
            hibak.add("A születési hely megadása kötelező.");
        } else if (szinesz.getSzuletesihely().length() > 100) {
            hibak.add("A születési hely legfeljebb 100 karakter lehet.");
        }
        if (szinesz.getHalalozasihely() != null && szinesz.getHalalozasihely().length() > 100) {
            hibak.add("A halálozási hely legfeljebb 100 karakter lehet.");
        }
        if (szinesz.getSzuletett() == null) {
            hibak.add("A születési dátum megadása kötelező.");
        } else if (szinesz.getSzuletett().isAfter(ma)) {
            hibak.add("A születési dátum nem lehet a jövőben.");
        }
        if (szinesz.getValasztas() == null) {
            hibak.add("A választás dátumának megadása kötelező.");
        } else if (szinesz.getValasztas().isAfter(ma)) {
            hibak.add("A választás dátuma nem lehet a jövőben.");
        } else if (szinesz.getSzuletett() != null && !szinesz.getValasztas().isAfter(szinesz.getSzuletett())) {
            hibak.add("A választás dátuma a születési dátum után kell legyen.");
        }
        if (szinesz.getElhunyt() != null) {
            if (szinesz.getElhunyt().isAfter(ma)) {
                hibak.add("Az elhalálozás dátuma nem lehet a jövőben.");
            } else if (szinesz.getSzuletett() != null && szinesz.getElhunyt().isBefore(szinesz.getSzuletett())) {
                hibak.add("Az elhalálozás dátuma nem lehet korábbi a születési dátumnál.");
            }
        } else if (szinesz.getHalalozasihely() != null) {
            hibak.add("Halálozási helyet csak az elhalálozás dátumával együtt adhat meg.");
        }
        return hibak;
    }

    private String tisztit(String szoveg) {
        if (szoveg == null || szoveg.trim().isEmpty()) {
            return null;
        }
        return szoveg.trim();
    }
}
