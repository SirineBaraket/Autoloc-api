package tn.esprit.autolocapi.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocapi.domain.Reservation;
@Repository
public interface IReservationRepository extends CrudRepository<Reservation,Long> {
}
