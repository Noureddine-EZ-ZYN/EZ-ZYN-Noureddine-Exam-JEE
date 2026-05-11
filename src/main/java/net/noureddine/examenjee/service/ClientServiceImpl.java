package net.noureddine.examenjee.service;
import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.ClientDTO;
import net.noureddine.examenjee.entities.Client;
import net.noureddine.examenjee.mappers.ApplicationMapper;
import net.noureddine.examenjee.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private ClientRepository clientRepository;
    private ApplicationMapper mapper;

    @Override
    public ClientDTO saveClient(ClientDTO dto) {
        Client entity = mapper.fromClientDTO(dto);
        Client saved = clientRepository.save(entity);
        return mapper.fromClient(saved);
    }

    @Override
    public ClientDTO getClient(Long id) {
        Client entity = clientRepository.findById(id).orElse(null);
        return entity != null ? mapper.fromClient(entity) : null;
    }

    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(mapper::fromClient)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDTO updateClient(ClientDTO dto) {
        Client entity = mapper.fromClientDTO(dto);
        Client updated = clientRepository.save(entity);
        return mapper.fromClient(updated);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
}