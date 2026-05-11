package net.noureddine.examenjee.service;

import lombok.AllArgsConstructor;
import net.noureddine.examenjee.dtos.ContratAssuranceDTO;
import net.noureddine.examenjee.dtos.ContratAutomobileDTO;
import net.noureddine.examenjee.dtos.ContratHabitationDTO;
import net.noureddine.examenjee.dtos.ContratSanteDTO;
import net.noureddine.examenjee.entities.ContratAssurance;

import net.noureddine.examenjee.entities.ContratAutomobile;
import net.noureddine.examenjee.entities.ContratHabitation;
import net.noureddine.examenjee.entities.ContratSante;
import net.noureddine.examenjee.enums.StatutContrat;
import net.noureddine.examenjee.mappers.ApplicationMapper;
import net.noureddine.examenjee.repository.ContratAssuranceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class ContratAssuranceServiceImpl implements ContratAssuranceService {

    private final ContratAssuranceRepository repository;
    private final ApplicationMapper mapper;

    @Override
    public ContratAssuranceDTO saveContrat(ContratAssuranceDTO dto) {

        ContratAssurance entity = mapToEntity(dto);

        entity.setStatut(StatutContrat.valueOf(dto.getStatut()));

        ContratAssurance saved = repository.save(entity);

        return mapToDTO(saved);
    }

    @Override
    public ContratAssuranceDTO getContrat(Long id) {

        ContratAssurance entity = repository.findById(id).orElse(null);

        if (entity == null) return null;

        return mapToDTO(entity);
    }

    @Override
    public List<ContratAssuranceDTO> getAllContrats() {

        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ContratAssuranceDTO updateContrat(ContratAssuranceDTO dto) {

        ContratAssurance entity = mapToEntity(dto);

        entity.setStatut(StatutContrat.valueOf(dto.getStatut()));

        ContratAssurance updated = repository.save(entity);

        return mapToDTO(updated);
    }

    @Override
    public void deleteContrat(Long id) {
        repository.deleteById(id);
    }
    private ContratAssurance mapToEntity(ContratAssuranceDTO dto) {

        if (dto instanceof ContratAutomobileDTO auto) {
            return mapper.fromContratAutoDTO(auto);
        }

        if (dto instanceof ContratHabitationDTO hab) {
            return mapper.fromContratHabitationDTO(hab);
        }

        if (dto instanceof ContratSanteDTO sante) {
            return mapper.fromContratSanteDTO(sante);
        }

        throw new RuntimeException("Type de contrat inconnu");
    }





    private ContratAssuranceDTO mapToDTO(ContratAssurance entity) {

        if (entity instanceof ContratAutomobile auto) {
            return mapper.fromContratAuto(auto);
        }

        if (entity instanceof ContratHabitation hab) {
            return mapper.fromContratHabitation(hab);
        }

        if (entity instanceof ContratSante sante) {
            return mapper.fromContratSante(sante);
        }

        throw new RuntimeException("Type de contrat inconnu");
    }
}
