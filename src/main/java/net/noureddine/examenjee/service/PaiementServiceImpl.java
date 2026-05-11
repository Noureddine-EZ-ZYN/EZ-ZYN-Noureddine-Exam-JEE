package net.noureddine.examenjee.service;


import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.PaiementDTO;
import net.noureddine.examenjee.entities.Paiement;
import net.noureddine.examenjee.mappers.ApplicationMapper;
import net.noureddine.examenjee.repository.PaiementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PaiementServiceImpl implements PaiementService {

    private PaiementRepository repository;
    private ApplicationMapper mapper;

    @Override
    public PaiementDTO savePaiement(PaiementDTO dto) {
        Paiement entity = mapper.fromPaiementDTO(dto);
        Paiement saved = repository.save(entity);
        return mapper.fromPaiement(saved);
    }

    @Override
    public PaiementDTO getPaiement(Long id) {
        Paiement entity = repository.findById(id).orElse(null);
        return entity != null ? mapper.fromPaiement(entity) : null;
    }

    @Override
    public List<PaiementDTO> getAllPaiements() {
        return repository.findAll()
                .stream()
                .map(mapper::fromPaiement)
                .collect(Collectors.toList());
    }

    @Override
    public PaiementDTO updatePaiement(PaiementDTO dto) {
        Paiement entity = mapper.fromPaiementDTO(dto);
        Paiement updated = repository.save(entity);
        return mapper.fromPaiement(updated);
    }

    @Override
    public void deletePaiement(Long id) {
        repository.deleteById(id);
    }
}