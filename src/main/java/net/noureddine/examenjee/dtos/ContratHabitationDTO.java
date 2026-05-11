package net.noureddine.examenjee.dtos;

import lombok.Data;

@Data
public class ContratHabitationDTO extends ContratAssuranceDTO {

    private String typeLogement;

    private String adresseLogement;

    private double superficie;
}