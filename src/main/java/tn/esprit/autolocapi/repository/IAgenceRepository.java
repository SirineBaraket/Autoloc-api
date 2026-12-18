package tn.esprit.autolocapi.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Agence;
@Repository
public interface IAgenceRepository extends CrudRepository<Agence,Long> {
}
