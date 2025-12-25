package org.xproce.biblio.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.xproce.biblio.dao.entities.Emprunt;
import org.xproce.biblio.dao.entities.Utilisateur;
import org.xproce.biblio.dao.repositories.UtilisateurRepository;
import org.xproce.biblio.metier.IEmpruntService;

@Controller
public class EmpruntController {
    @Autowired
    private IEmpruntService empruntService;
    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @PostMapping("/emprunts/new")
    public String ajouterEmprunt(Emprunt emprunt){
        empruntService.addEmprunt(emprunt);
        return "redirect:/list_emprunts";
    }

    @GetMapping("/emprunts")
    public String list_emprunts(Model model, @RequestParam Integer id_util){
        Utilisateur utilisateur = utilisateurRepository.findById(id_util).orElse(null);
        if(utilisateur != null){
            model.addAttribute("emprunts", empruntService.getAllEmpruntsByUtilisateur(utilisateur));
        }
        return "list_emprunts";
    }
}
