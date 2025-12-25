package org.xproce.biblio.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String prenom;
    private String email;
    @OneToMany(mappedBy = "utilisateur", fetch = FetchType.LAZY)
    private Collection<Livre> livre;
    @OneToMany(mappedBy = "utilisateur", fetch = FetchType.LAZY)
    private Collection<Emprunt> emprunt;
}
