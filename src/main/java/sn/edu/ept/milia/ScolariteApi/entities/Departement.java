package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "departement")
public class Departement {
    @Id
    private String code;

    @Column(nullable = false, unique = true)
    private String libelle;

    @Embedded
    private Contact contact;

}