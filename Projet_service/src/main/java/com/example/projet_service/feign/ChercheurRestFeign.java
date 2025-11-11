package com.example.projet_service.feign;

import com.example.projet_service.module.Chercheur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Chercheur-service", url = "http://localhost:8082") // port of ChercheurService
public interface ChercheurRestFeign {

    @GetMapping("/Chercheurs/{id}")
    Chercheur Chercheur_ByID(@PathVariable Long id);
}

