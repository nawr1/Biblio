package org.xproce.biblio.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Date;

@Entity
@Data
@Table(name="livre")
@NoArgsConstructor
@AllArgsConstructor
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String titre;
    private String auteur;
    private Date datPublication;
    private String isbn;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne
    private Utilisateur utilisateur;
    @OneToMany(mappedBy = "livre", fetch = FetchType.LAZY)
    private Collection<Emprunt> emprunt;
}
