package tn.esprit.autolocapi.service;

import java.util.List;
import tn.esprit.autolocapi.domain.Reservation;

public interface IReservationService {

    Reservation create(Reservation entity);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation entity);
    void deleteById(Long id);
}
