# Trade Empire

## 1. Présentation

Trade Empire est un projet fictif inspiré d'une application d'achat et de vente d'actions. Le prix est une donnée saisie à l'achat, sans cours de marché. La simulation des cours est une évolution prévue.

## 2. Routes et accès

| Méthode | Route | Accès | Réponses |
|---|---|---|---|
| GET | `/api/positions` | Sans authentification | 200 |
| GET | `/api/positions/{id}` | Sans authentification | 200 ou 404 |
| POST | `/api/positions` | Utilisateur authentifié | 201 ou 400 ; 401 sans authentification |
| PUT | `/api/positions/{id}` | Utilisateur authentifié | 200, 400 ou 404 |
| DELETE | `/api/positions/{id}` | Rôle `ADMIN` uniquement | 204, 403 ou 404 |

## 3. Rôles et comptes de démo

- `user` / `user123` : rôle `USER`
- `admin` / `admin123` : rôle `ADMIN`

## 4. Choix de conception

- Le champ `owner` est renseigné côté serveur à partir de l'utilisateur connecté. Le client ne peut ni le fournir ni le modifier.
- Le PUT ne modifie que `symbole`, `prixAchat` et `quantite`. Il ne permet pas de changer le propriétaire (`owner`).
- La validation est côté serveur (`@Valid` sur le DTO). La validation côté front n'est qu'une aide à la saisie.
- Sécurité de l'API : la protection CSRF est désactivée pour `/api/**`. L'API est sans session, authentifiée par HTTP Basic à chaque requête, et ne repose pas sur des cookies qu'un navigateur enverrait automatiquement. Le CSRF reste actif pour le reste de l'application.

## 5. Tests

Lancer les tests avec :

```bash
./mvnw test
```

Ils comprennent 5 tests :

- deux tests unitaires sur `Position.montant()` : quantité positive (120,50 × 5 = 602,50) et quantité nulle (0) ;
- deux tests d'intégration avec MockMvc : un `DELETE` par un utilisateur `USER` renvoie 403, un `POST` sans authentification renvoie 401 ;
- un test de démarrage du contexte Spring (`contextLoads`).

Il n'existe pas encore de test sur les réponses de succès (200, 201, 204) ni sur les erreurs de validation (400, 404). Ces cas restent à couvrir.

## 6. Limites et évolutions

- **Propriété des positions** : tout utilisateur authentifié peut modifier toute position. La restriction au propriétaire est une évolution prévue.
- **Mots de passe** : les mots de passe de démo (`user123`, `admin123`) sont écrits en clair dans `SecurityConfig`, pour la démo uniquement. Ils sont encodés en BCrypt en mémoire au démarrage, mais le secret reste visible dans le code. En production, ils seraient stockés hors du code (base de données ou gestionnaire de secrets).
- **Évolutions prévues** : catalogue d'actions séparé, fractions d'actions (`BigDecimal`), cours simulés, ordres et portefeuille.
