package com.example.banqueservices.repository;

import com.example.banqueservices.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CompteRepository extends JpaRepository<Compte,Integer>  {

}
