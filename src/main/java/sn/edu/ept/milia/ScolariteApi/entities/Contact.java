package sn.edu.ept.milia.ScolariteApi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Contact {

    @Column(name = "tel1")
    private String telephone1;

    @Column(name = "tel2")
    private String telephone2;

    @Column(nullable = false, unique = true)
    private String email;

    private String adresse;
}
