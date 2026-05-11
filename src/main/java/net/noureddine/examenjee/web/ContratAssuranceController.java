package net.noureddine.examenjee.web;


import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.ContratAssuranceDTO;
import net.noureddine.examenjee.service.ContratAssuranceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@AllArgsConstructor
public class ContratAssuranceController {

    private ContratAssuranceService contratService;

    @PostMapping
    public ContratAssuranceDTO save(@RequestBody ContratAssuranceDTO dto) {
        return contratService.saveContrat(dto);
    }

    @GetMapping("/{id}")
    public ContratAssuranceDTO get(@PathVariable Long id) {
        return contratService.getContrat(id);
    }

    @GetMapping
    public List<ContratAssuranceDTO> getAll() {
        return contratService.getAllContrats();
    }

    @PutMapping
    public ContratAssuranceDTO update(@RequestBody ContratAssuranceDTO dto) {
        return contratService.updateContrat(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        contratService.deleteContrat(id);
    }
}
