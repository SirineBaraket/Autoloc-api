package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Maintenance;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IMaintenanceRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance create(Maintenance entity) {
        if (entity.getIdMaintenance() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Maintenance ne doit pas avoir d'identifiant");
        }
        return maintenanceRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Maintenance> findAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance update(Long id, Maintenance entity) {
        Maintenance existing = findById(id);
        if (entity.getIdMaintenance() != null && !id.equals(entity.getIdMaintenance())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        existing.setDateDebut(entity.getDateDebut());
        existing.setDateFin(entity.getDateFin());
        existing.setDescription(entity.getDescription());
        if (entity.getVehicule() != null) {
            existing.setVehicule(entity.getVehicule());
        }
        return maintenanceRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        maintenanceRepository.delete(findById(id));
    }
}
