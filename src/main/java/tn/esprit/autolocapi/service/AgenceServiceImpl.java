package tn.esprit.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autolocapi.repository.IAgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService{

    private final IAgenceRepository agenceRepository;
    @Override
    public Agence create(Agence agence) {
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau Agence ne doit pas avoir d'identifiant");
        }
        return agenceRepository.save(agence);
    }
    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }
    @Override
    public List<Agence> findAll(){

        return agenceRepository.findAll();
    }
    @Override
    public Agence update(Long id, Agence agence) {
        Agence existant = findById(id);
        existant.setAdresse(agence.getAdresse());
        existant.setNom(agence.getNom());
        existant.setTelephone(agence.getTelephone());
        existant.setVille(agence.getVille());
        return agenceRepository.save(existant);
    }
    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }
}
