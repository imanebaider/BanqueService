package com.example.banqueservices.mappers;

import com.example.banqueservices.dto.RequestCompteDto;
import com.example.banqueservices.dto.ResponseCompteDto;
import com.example.banqueservices.entities.Compte;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {
   public Compte DTO_to_Entity(RequestCompteDto requestCompteDto) {
       Compte compte = new Compte();
       BeanUtils.copyProperties(requestCompteDto, compte);
       return compte;
   }
   public ResponseCompteDto Entity_to_DTO(Compte compte) {
       ResponseCompteDto responseCompteDto = new ResponseCompteDto();
       BeanUtils.copyProperties(compte , responseCompteDto);
       return responseCompteDto;
   }
}


