package net.noureddine.examenjee.dtos;

import lombok.Data;

@Data
public class ContratSanteDTO extends ContratAssuranceDTO {

    private String niveauCouverture;

    private int nombrePersonnesCouvertes;
}