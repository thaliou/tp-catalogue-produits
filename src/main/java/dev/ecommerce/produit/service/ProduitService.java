package dev.ecommerce.produit.service;

import dev.ecommerce.produit.dto.ProduitRequest;
import dev.ecommerce.produit.dto.ProduitResponse;
import dev.ecommerce.produit.exception.ProduitNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProduitService {

    private final Map<Long, ProduitResponse> catalogue = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProduitService() {
        ajouter(new ProduitRequest("Clavier mécanique", 75.0, 12));
        ajouter(new ProduitRequest("Souris sans fil", 35.5, 25));
    }

    public List<ProduitResponse> lister(Double prixMax) {
        return catalogue.values().stream()
                .filter(p -> prixMax == null || p.prix() <= prixMax)
                .toList();
    }

    public ProduitResponse trouver(Long id) {
        ProduitResponse produit = catalogue.get(id);
        if (produit == null) {
            throw new ProduitNotFoundException(id);
        }
        return produit;
    }

    public ProduitResponse ajouter(ProduitRequest req) {
        long id = idGenerator.getAndIncrement();
        ProduitResponse nouveau = new ProduitResponse(id, req.nom(), req.prix(), req.stock());
        catalogue.put(id, nouveau);
        return nouveau;
    }

    public ProduitResponse modifier(Long id, ProduitRequest req) {
        if (!catalogue.containsKey(id)) {
            throw new ProduitNotFoundException(id);
        }
        ProduitResponse maj = new ProduitResponse(id, req.nom(), req.prix(), req.stock());
        catalogue.put(id, maj);
        return maj;
    }

    public void supprimer(Long id) {
        if (catalogue.remove(id) == null) {
            throw new ProduitNotFoundException(id);
        }
    }
}