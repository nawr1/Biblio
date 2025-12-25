package org.xproce.biblio.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@Table(name = "emprunt")
@NoArgsConstructor
@AllArgsConstructor
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Date dateEmplrunt;
    private Date dateRetourPrevu;
    @ManyToOne
    private Utilisateur utilisateur;
    @ManyToOne
    private Livre livre;
}
