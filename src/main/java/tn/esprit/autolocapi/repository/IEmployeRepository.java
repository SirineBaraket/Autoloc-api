package tn.esprit.autolocapi.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Employe;
@Repository
public interface IEmployeRepository extends CrudRepository<Employe,Long> {
}
