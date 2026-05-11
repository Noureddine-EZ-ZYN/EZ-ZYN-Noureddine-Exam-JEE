package net.noureddine.examenjee.dtos;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ContratAssuranceDTO {

    private Long id;

    private Date dateSouscription;

    private String statut;

    private String typeContrat;

    private Date dateValidation;

    private double montantCotisation;

    private int dureeContrat;

    private double tauxCouverture;
}