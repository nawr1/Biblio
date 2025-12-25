package org.xproce.biblio.dao.repositories;

import org.xproce.biblio.dao.entities.Livre;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre,Integer> {
}
