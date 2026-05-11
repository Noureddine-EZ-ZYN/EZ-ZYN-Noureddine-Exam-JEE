package net.noureddine.examenjee.service;

import net.noureddine.examenjee.dtos.PaiementDTO;

import java.util.List;

public interface PaiementService {

    PaiementDTO savePaiement(PaiementDTO paiementDTO);

    PaiementDTO getPaiement(Long id);

    List<PaiementDTO> getAllPaiements();

    PaiementDTO updatePaiement(PaiementDTO paiementDTO);

    void deletePaiement(Long id);
}
