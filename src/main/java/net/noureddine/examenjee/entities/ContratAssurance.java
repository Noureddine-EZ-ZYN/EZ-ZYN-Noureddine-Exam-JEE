package net.noureddine.examenjee.entities;


import jakarta.persistence.*;
import lombok.*;
import net.noureddine.examenjee.enums.StatutContrat;

import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class ContratAssurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateSouscription;

    @Enumerated(EnumType.STRING)
    private StatutContrat statut;

    @Temporal(TemporalType.DATE)
    private Date dateValidation;

    private double montantCotisation;

    private int dureeContrat;

    private double tauxCouverture;

    @ManyToOne
    private Client client;

    @OneToMany(mappedBy = "contrat", cascade = CascadeType.ALL)
    private List<Paiement> paiements;
}