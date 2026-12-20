package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IEquipementRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    @Override
    public Equipement create(Equipement entity) {
        if (entity.getIdEquipement() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Equipement ne doit pas avoir d'identifiant");
        }
        return equipementRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement findById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> findAll() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement update(Long id, Equipement entity) {
        Equipement existing = findById(id);
        if (entity.getIdEquipement() != null && !id.equals(entity.getIdEquipement())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        existing.setLibelle(entity.getLibelle());
        return equipementRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        equipementRepository.delete(findById(id));
    }
}
