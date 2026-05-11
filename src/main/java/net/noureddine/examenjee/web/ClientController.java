package net.noureddine.examenjee.web;
import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.ClientDTO;
import net.noureddine.examenjee.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@AllArgsConstructor
public class ClientController {

    private ClientService clientService;

    @PostMapping
    public ClientDTO saveClient(@RequestBody ClientDTO dto) {
        return clientService.saveClient(dto);
    }

    @GetMapping("/{id}")
    public ClientDTO getClient(@PathVariable Long id) {
        return clientService.getClient(id);
    }

    @GetMapping
    public List<ClientDTO> getAllClients() {
        return clientService.getAllClients();
    }

    @PutMapping
    public ClientDTO updateClient(@RequestBody ClientDTO dto) {
        return clientService.updateClient(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }
}