package com.example.banqueservices.service;

import com.example.banqueservices.dto.RequestCompteDto;
import com.example.banqueservices.dto.ResponseCompteDto;

import java.util.List;

public interface CompteService {

    public ResponseCompteDto Add_Compte(RequestCompteDto requestCompteDto);
    public List<ResponseCompteDto> GetAllCompte();
    public ResponseCompteDto GetCompteByID(Integer id);
    public ResponseCompteDto Update_Compte( Integer id ,RequestCompteDto requestCompteDto);
    public void Delete_Compte(Integer id);
    public ResponseCompteDto Crediter(Integer id,Double m);
    public ResponseCompteDto Debiter(Integer id,Double m);

}