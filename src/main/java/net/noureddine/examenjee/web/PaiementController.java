package net.noureddine.examenjee.web;

import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.PaiementDTO;
import net.noureddine.examenjee.service.PaiementService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/paiements")
@AllArgsConstructor
public class PaiementController {

    private PaiementService paiementService;

    @PostMapping
    public PaiementDTO save(@RequestBody PaiementDTO dto) {
        return paiementService.savePaiement(dto);
    }

    @GetMapping("/{id}")
    public PaiementDTO get(@PathVariable Long id) {
        return paiementService.getPaiement(id);
    }

    @GetMapping
    public List<PaiementDTO> getAll() {
        return paiementService.getAllPaiements();
    }

    @PutMapping
    public PaiementDTO update(@RequestBody PaiementDTO dto) {
        return paiementService.updatePaiement(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        paiementService.deletePaiement(id);
    }
}