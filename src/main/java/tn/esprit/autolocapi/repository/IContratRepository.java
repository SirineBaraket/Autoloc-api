package tn.esprit.autolocapi.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Contrat;
@Repository
public interface IContratRepository extends CrudRepository<Contrat,Long> {
}
