package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Employe;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IEmployeRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;

    @Override
    public Employe create(Employe entity) {
        if (entity.getIdEmploye() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Employe ne doit pas avoir d'identifiant");
        }
        return employeRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Employe findById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe update(Long id, Employe entity) {
        Employe existing = findById(id);
        if (entity.getIdEmploye() != null && !id.equals(entity.getIdEmploye())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        existing.setNom(entity.getNom());
        existing.setPrenom(entity.getPrenom());
        existing.setRole(entity.getRole());
        if (entity.getAgence() != null) {
            existing.setAgence(entity.getAgence());
        }
        return employeRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        employeRepository.delete(findById(id));
    }
}
