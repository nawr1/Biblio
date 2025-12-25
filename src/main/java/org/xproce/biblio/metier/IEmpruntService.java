package org.xproce.biblio.metier;

import org.xproce.biblio.dao.entities.Emprunt;
import org.xproce.biblio.dao.entities.Utilisateur;

import java.util.List;

public interface IEmpruntService {
    public Emprunt addEmprunt(Emprunt emprunt);
    public Emprunt updateEmprunt(Emprunt emprunt);
    public Emprunt deleteEmprunt(Integer id);
    public List<Emprunt> getAllEmprunts();
    public List<Emprunt> getAllEmpruntsByUtilisateur(Utilisateur utilisateur);
}
