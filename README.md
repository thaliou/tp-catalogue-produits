# TP — API REST Catalogue de Produits (Spring Boot)

API REST développée avec **Spring Boot** pour gérer un catalogue de produits en mémoire. Le code est organisé en couches (`controller`, `service`, `dto`, `exception`), valide les entrées et renvoie les statuts HTTP appropriés.

## Stack technique

- **Java** (Records, Streams)
- **Spring Boot** (Spring Web, Bean Validation)
- **Maven** (wrapper `./mvnw`)
- **Stockage** : en mémoire (`ConcurrentHashMap` + `AtomicLong` pour les identifiants)

## Architecture du projet

```text
src/main/java/dev/ecommerce/produit/
├── TpCatalogueProduitsApplication.java
├── controller/
│   └── ProduitController.java
├── service/
│   └── ProduitService.java
├── dto/
│   ├── ProduitRequest.java
│   └── ProduitResponse.java
└── exception/
    └── ProduitNotFoundException.java
```

## Lancer l'application

À la racine du projet :

```bash
./mvnw spring-boot:run
```

Sous Windows :

```bash
mvnw.cmd spring-boot:run
```

L'application démarre sur `http://localhost:8080`.

## Endpoints disponibles

Base : `/api/v1/produits`

| Méthode  | Endpoint                 | Description                                                  | Statuts          |
|----------|--------------------------|--------------------------------------------------------------|------------------|
| `GET`    | `/api/v1/produits`       | Liste tous les produits (filtre optionnel `?prixMax=...`)    | 200, 400         |
| `GET`    | `/api/v1/produits/{id}`  | Récupère un produit par son identifiant                      | 200, 404         |
| `POST`   | `/api/v1/produits`       | Ajoute un nouveau produit                                    | 201, 400         |
| `PUT`    | `/api/v1/produits/{id}`  | Modifie un produit existant                                  | 200, 400, 404    |
| `DELETE` | `/api/v1/produits/{id}`  | Supprime un produit existant                                 | 204, 404         |

### Exemple de corps JSON (POST / PUT)

```json
{
  "nom": "Écran 27 pouces",
  "prix": 249.99,
  "stock": 5
}
```

### Exemples avec curl

```bash
# Créer un produit
curl -X POST http://localhost:8080/api/v1/produits \
  -H "Content-Type: application/json" \
  -d '{"nom": "Écran 27 pouces", "prix": 249.99, "stock": 5}'

# Lister les produits à moins de 300
curl "http://localhost:8080/api/v1/produits?prixMax=300"

# Supprimer le produit 1
curl -X DELETE http://localhost:8080/api/v1/produits/1
```

## Tests

Tous les endpoints et leurs statuts (200, 201, 204, 400, 404) ont été vérifiés avec **Postman**.

## Auteur

**Aliou THIAM** — Élève ingénieur SID, Polytech Diamniadio (UAM)
