package net.noureddine.examenjee.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import net.noureddine.examenjee.enums.NiveauCouverture;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContratSante extends ContratAssurance {

    @Enumerated(EnumType.STRING)
    private NiveauCouverture niveauCouverture;

    private int nombrePersonnesCouvertes;
}