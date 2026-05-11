package net.noureddine.examenjee.mappers;

import net.noureddine.examenjee.dtos.*;
import net.noureddine.examenjee.entities.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;


@Service
public class ApplicationMapper {

    // ================= CLIENT =================
    public ClientDTO fromClient(Client entity) {
        ClientDTO dto = new ClientDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public Client fromClientDTO(ClientDTO dto) {
        Client entity = new Client();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    // ================= PAIEMENT =================
    public PaiementDTO fromPaiement(Paiement entity) {
        PaiementDTO dto = new PaiementDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public Paiement fromPaiementDTO(PaiementDTO dto) {
        Paiement entity = new Paiement();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    // =========================================================
    // =============== CONTRAT AUTOMOBILE =======================
    // =========================================================
    public ContratAutomobileDTO fromContratAuto(ContratAutomobile entity) {
        ContratAutomobileDTO dto = new ContratAutomobileDTO();
        BeanUtils.copyProperties(entity, dto);

        if (entity.getStatut() != null)
            dto.setStatut(entity.getStatut().name());

        return dto;
    }

    public ContratAutomobile fromContratAutoDTO(ContratAutomobileDTO dto) {
        ContratAutomobile entity = new ContratAutomobile();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    // =========================================================
    // =============== CONTRAT HABITATION ======================
    // =========================================================
    public ContratHabitationDTO fromContratHabitation(ContratHabitation entity) {
        ContratHabitationDTO dto = new ContratHabitationDTO();
        BeanUtils.copyProperties(entity, dto);

        if (entity.getStatut() != null)
            dto.setStatut(entity.getStatut().name());

        return dto;
    }

    public ContratHabitation fromContratHabitationDTO(ContratHabitationDTO dto) {
        ContratHabitation entity = new ContratHabitation();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    // =========================================================
    // =============== CONTRAT SANTE ===========================
    // =========================================================
    public ContratSanteDTO fromContratSante(ContratSante entity) {
        ContratSanteDTO dto = new ContratSanteDTO();
        BeanUtils.copyProperties(entity, dto);

        if (entity.getStatut() != null)
            dto.setStatut(entity.getStatut().name());

        return dto;
    }

    public ContratSante fromContratSanteDTO(ContratSanteDTO dto) {
        ContratSante entity = new ContratSante();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }
}