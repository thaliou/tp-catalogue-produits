package dev.ecommerce.produit.dto;

public record ProduitResponse(
    Long id,
    String nom,
    Double prix,
    Integer stock
) {}