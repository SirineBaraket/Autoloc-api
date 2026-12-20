package tn.esprit.autolocapi.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Paiement;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IPaiementRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final IContratService contratService;

    @Override
    public Paiement create(Paiement entity) {
        if (entity.getIdPaiement() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle ressource Paiement ne doit pas avoir d'identifiant");
        }
        if (entity.getContrat() == null || entity.getContrat().getIdContrat() == null) {
            throw new IllegalArgumentException("Le contrat du paiement est obligatoire");
        }
        return contratService.addPaiement(entity.getContrat().getIdContrat(), entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement findById(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement update(Long id, Paiement entity) {
        Paiement existing = findById(id);
        if (entity.getIdPaiement() != null && !id.equals(entity.getIdPaiement())) {
            throw new IllegalArgumentException("L'identifiant du corps ne correspond pas à l'identifiant demandé");
        }
        return contratService.updatePaiement(
                existing.getContrat().getIdContrat(), id, entity);
    }

    @Override
    public void deleteById(Long id) {
        Paiement existing = findById(id);
        contratService.removePaiement(existing.getContrat().getIdContrat(), id);
    }
}
