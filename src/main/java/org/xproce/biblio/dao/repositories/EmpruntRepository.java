package org.xproce.biblio.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.xproce.biblio.dao.entities.Emprunt;
import org.xproce.biblio.dao.entities.Utilisateur;

import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt,Integer> {
    public List<Emprunt> findAllByUtilisateur(Utilisateur utilisateur);
}
