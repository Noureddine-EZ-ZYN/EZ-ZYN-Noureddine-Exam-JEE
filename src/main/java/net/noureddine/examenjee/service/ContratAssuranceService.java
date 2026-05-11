package net.noureddine.examenjee.service;
import net.noureddine.examenjee.dtos.ContratAssuranceDTO;

import java.util.List;

public interface ContratAssuranceService {

    ContratAssuranceDTO saveContrat(ContratAssuranceDTO contratDTO);

    ContratAssuranceDTO getContrat(Long id);

    List<ContratAssuranceDTO> getAllContrats();

    ContratAssuranceDTO updateContrat(ContratAssuranceDTO contratDTO);

    void deleteContrat(Long id);
}
