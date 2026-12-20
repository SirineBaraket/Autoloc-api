package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IReservationRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;

    @Override
    public Reservation create(Reservation entity) {
        if (entity.getIdReservation() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Reservation ne doit pas avoir d'identifiant");
        }
        return reservationRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation update(Long id, Reservation entity) {
        Reservation existing = findById(id);
        if (entity.getIdReservation() != null && !id.equals(entity.getIdReservation())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        existing.setDateDebut(entity.getDateDebut());
        existing.setDateFin(entity.getDateFin());
        existing.setStatut(entity.getStatut());
        if (entity.getClient() != null) {
            existing.setClient(entity.getClient());
        }
        if (entity.getVehicule() != null) {
            existing.setVehicule(entity.getVehicule());
        }
        return reservationRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        reservationRepository.delete(findById(id));
    }
}
