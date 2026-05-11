package net.noureddine.examenjee.repository;

import net.noureddine.examenjee.entities.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

}