package sn.edu.ept.milia.ScolariteApi.dto;

import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;

import java.time.LocalDate;

public record EtudiantSimple(
        Integer id,
        String prenom,
        String nom,
        LocalDate dateNaissance,
        String numCarte) {

    public static EtudiantSimple from(Etudiant e){
        return new EtudiantSimple(
                e.getId(),
                e.getPrenom(),
                e.getNom(),
                e.getDateNaissance(),
                e.getCarte()==null?null: e.getCarte().getNumero()
        );
    }
}
