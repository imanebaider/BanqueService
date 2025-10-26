package com.example.banqueservices.service;

import com.example.banqueservices.dto.RequestCompteDto;
import com.example.banqueservices.dto.ResponseCompteDto;
import com.example.banqueservices.entities.Compte;
import com.example.banqueservices.mappers.CompteMapper;
import com.example.banqueservices.repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    public CompteServiceImpl(CompteRepository compteRepository, CompteMapper compteMapper) {
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;
    }

    // Ajouter un compte
    @Override
    public ResponseCompteDto Add_Compte(RequestCompteDto requestCompteDto) {
        Compte compte = compteMapper.DTO_to_Entity(requestCompteDto);        // DTO en entities
        Compte saved_compte = compteRepository.save(compte);// save en BD
        return compteMapper.Entity_to_DTO(saved_compte);
    }

// Liste des comptes
    @Override
    public List<ResponseCompteDto> GetAllCompte() {
        List<Compte> comptes = compteRepository.findAll();
        List<ResponseCompteDto> compteDTos = new ArrayList<>();

        for (Compte c : comptes) {
            compteDTos.add(compteMapper.Entity_to_DTO(c));
        }
        return compteDTos;
    }
    @Override
    public ResponseCompteDto GetCompteByID(Integer id) {
        Compte compte = compteRepository.findById(id).orElseThrow();

        return compteMapper.Entity_to_DTO(compte);
    }

    @Override
    public ResponseCompteDto Update_Compte(Integer id, RequestCompteDto requestCompteDto) {
        Compte new_compte = compteMapper.DTO_to_Entity(requestCompteDto);
        Compte compte = compteRepository.findById(id)
                .orElseThrow(); //compte non trouvé

        if (new_compte.getNom() != null) compte.setNom(new_compte.getNom());
        if (new_compte.getTel() != null) compte.setTel(new_compte.getTel());
        if (new_compte.getSolde() != null) compte.setSolde(new_compte.getSolde());

        Compte saved_compte = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved_compte);
    }

    @Override
    public void Delete_Compte(Integer id) {
        compteRepository.deleteById(id);
    }

    @Override
    public ResponseCompteDto Crediter(Integer id, Double m) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(); //non trouvé le compte

        compte.setSolde(compte.getSolde() + m);
        Compte saved = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved);
    }

    @Override
    public ResponseCompteDto Debiter(Integer id, Double m) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow();

        if (compte.getSolde() >= m) {
            compte.setSolde(compte.getSolde() - m);
        } else {
            throw new RuntimeException("Solde insuffisant");
        }

        Compte saved = compteRepository.save(compte);
        return compteMapper.Entity_to_DTO(saved);
    }
}
