package net.noureddine.examenjee.dtos;

import lombok.Data;

@Data
public class ContratAutomobileDTO extends ContratAssuranceDTO {

    private String numeroImmatriculation;

    private String marqueVehicule;

    private String modeleVehicule;
}