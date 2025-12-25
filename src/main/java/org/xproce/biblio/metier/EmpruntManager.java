package org.xproce.biblio.metier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.biblio.dao.entities.Emprunt;
import org.xproce.biblio.dao.entities.Utilisateur;
import org.xproce.biblio.dao.repositories.EmpruntRepository;

import java.util.List;


@Service
public class EmpruntManager implements IEmpruntService {
    @Autowired
    private EmpruntRepository empruntRepository;

    @Override
    public Emprunt addEmprunt(Emprunt emprunt){
        return empruntRepository.save(emprunt);
    }

    @Override
    public Emprunt updateEmprunt(Emprunt emprunt){
        return empruntRepository.save(emprunt);
    }

    @Override
    public Emprunt deleteEmprunt(Integer id){
        Emprunt emprunt = empruntRepository.findById(id).orElse(null);
        if (emprunt != null) {
            empruntRepository.delete(emprunt);
        }
        return emprunt;
    }

    @Override
    public List<Emprunt> getAllEmprunts(){
        return empruntRepository.findAll();
    };
    @Override
    public List<Emprunt> getAllEmpruntsByUtilisateur(Utilisateur utilisateur){
        return empruntRepository.findAllByUtilisateur(utilisateur);
    }
}
