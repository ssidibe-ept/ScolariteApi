package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Filiere {
    @Id
    private String code;

    private String libelle;

    private String description;

    private Contact contact;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Departement departement;
}
