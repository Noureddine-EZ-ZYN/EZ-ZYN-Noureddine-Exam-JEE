package net.noureddine.examenjee.entities;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContratAutomobile extends ContratAssurance {

    private String numeroImmatriculation;

    private String marqueVehicule;

    private String modeleVehicule;
}