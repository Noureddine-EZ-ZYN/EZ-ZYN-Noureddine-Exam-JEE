package net.noureddine.examenjee.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import net.noureddine.examenjee.enums.TypeLogement;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContratHabitation extends ContratAssurance {

    @Enumerated(EnumType.STRING)
    private TypeLogement typeLogement;

    private String adresseLogement;

    private double superficie;
}
