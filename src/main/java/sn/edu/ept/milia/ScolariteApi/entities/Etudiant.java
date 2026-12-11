package sn.edu.ept.milia.ScolariteApi.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Getter
@Setter
@Entity
@Table(name = "APPRENANT")
public class Etudiant {
    @Schema(
            description = "identifiant de l'étudiant, doit etre unique",
            example = "5"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
            description = "Le nom de l'etudiant ( obligatoire )",
            example = "Bâ"
    )
    private String nom;

    @Schema(
            description = "Le prenom de l'etudiant ( obligatoire )",
            example = "Abdoulaye"
    )
    private String prenom;

    private String adresse;

    @Schema(
            description = "Numéro de telephone de l'étudiant ou d'un de ses parents",
            example = "+221 XX XXX XX XX"
    )
    @Column(unique = true, length = 20)
    @JsonIgnore
    private String telephone;

    @Column(unique = true, nullable = false, length = 50)
    private String email;


    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private LocalDateTime dateCreation;

    @Column(name = "SENEGALAIS", nullable = false)
    private Boolean isSenegalais;

    @Transient
    private Integer age;


    @OneToOne(mappedBy = "etudiant",
            fetch = FetchType.EAGER)
    private Carte carte;

    @Override
    public String toString() {
        return "id="+id+" prenom:"+prenom+" senegalais="+isSenegalais+" genre="+genre;
    }

    @PrePersist//avant d'inserer dans la BD
    public void onCreate(){
        dateCreation=LocalDateTime.now();
        dateModification=dateCreation;
    }

    @PreUpdate
    public void onUpdate(){
        dateModification=LocalDateTime.now();
    }

    @PostLoad
    public void calculAge(){
        if(dateNaissance!=null){
            age= Period.between(dateNaissance, LocalDate.now()).getYears();
        }
    }
}
