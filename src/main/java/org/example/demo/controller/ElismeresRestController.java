package org.example.demo.controller;
import org.example.demo.entity.Elismeres;
import org.example.demo.repository.ElismeresRepository;
import org.example.demo.repository.KapottRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/elismeresek")
public class ElismeresRestController {
    private final ElismeresRepository elismeresRepository;
    private final KapottRepository kapottRepository;

    public ElismeresRestController(ElismeresRepository elismeresRepository, KapottRepository kapottRepository) {
        this.elismeresRepository = elismeresRepository;
        this.kapottRepository = kapottRepository;
    }

    @GetMapping
    public List<Elismeres> olvasMind() {
        return elismeresRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Elismeres> olvasEgy(@PathVariable Integer id) {
        return elismeresRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Elismeres> letrehoz(@RequestBody Elismeres uj) {
        if (!helyesMegnevezes(uj.getMegnevezes())) {
            return ResponseEntity.badRequest().build();
        }
        Elismeres elismeres = new Elismeres(uj.getMegnevezes().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(elismeresRepository.save(elismeres));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Elismeres> modosit(@PathVariable Integer id, @RequestBody Elismeres adat) {
        Optional<Elismeres> elismeres = elismeresRepository.findById(id);
        if (elismeres.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        if (!helyesMegnevezes(adat.getMegnevezes())) {
            return ResponseEntity.badRequest().build();
        }
        elismeres.get().setMegnevezes(adat.getMegnevezes().trim());
        return ResponseEntity.ok(elismeresRepository.save(elismeres.get()));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> torol(@PathVariable Integer id) {
        Optional<Elismeres> elismeres = elismeresRepository.findById(id);
        if (elismeres.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        kapottRepository.deleteByElismeres(elismeres.get());
        elismeresRepository.delete(elismeres.get());
        return ResponseEntity.noContent().build();
    }

    private boolean helyesMegnevezes(String megnevezes) {
        return megnevezes != null && !megnevezes.trim().isEmpty() && megnevezes.trim().length() <= 150;
    }
}
