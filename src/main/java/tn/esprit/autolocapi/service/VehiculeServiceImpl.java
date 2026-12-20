package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;

    @Override
    public Vehicule create(Vehicule entity) {
        if (entity.getIdVehicule() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Vehicule ne doit pas avoir d'identifiant");
        }
        return vehiculeRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule update(Long id, Vehicule entity) {
        Vehicule existing = findById(id);
        if (entity.getIdVehicule() != null && !id.equals(entity.getIdVehicule())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        existing.setImmatriculation(entity.getImmatriculation());
        existing.setMarque(entity.getMarque());
        existing.setModele(entity.getModele());
        existing.setCategorie(entity.getCategorie());
        existing.setTarifJournalier(entity.getTarifJournalier());
        existing.setStatut(entity.getStatut());
        if (entity.getAgence() != null) {
            existing.setAgence(entity.getAgence());
        }
        if (entity.getEquipements() != null) {
            existing.setEquipements(entity.getEquipements());
        }
        return vehiculeRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        vehiculeRepository.delete(findById(id));
    }
}
