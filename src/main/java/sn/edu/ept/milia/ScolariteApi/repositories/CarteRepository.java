package sn.edu.ept.milia.ScolariteApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.ScolariteApi.entities.Carte;

public interface CarteRepository extends JpaRepository<Carte, Integer> {
}