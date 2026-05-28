# M2 Full Stack - Coordination Front Back - Rendu

## Question 1 

### Points positifs : 
- Technologie backend très utilisée et fiable. 
- Logique rapide mais adapté en conséquence vues la taille du projet
- Début de tests unitaires
- Avoir un accès au données avec Spring data JPA

### Points négatifs : 
- Couplage très fort entre le backend et le frontend. Impossible de faire évoluer l'un sans toucher à l'autre.
- Un seul dépôt pour le projet. Ce qui ne répond pas à l'attente de travail en parallèle des équipes back et front
- Pas de framework frontend qui laisse très peu de liberté et de sécurité.
- Pas d'API REST qui bloque un potentiel portage mobile ou un accès à un SWAGGER qui facilite le développement front
- Authentification avec les sessions 
- Déploiement manuel 
- Manque de test sur l'application, ce qui peut rendre l'évolution des fonctionnalités plus compliquée 
    - Tests unitaires qui ne couvrent pas la majorité de l'application
    - Pas de code coverage
    - Pas de test E2E

## Question 2

L'architecture qui correspondrait davantage au besoin du projet est une séparation du frontend et du backend. Avec un backend qui reste en Spring Boot car l'équipe est habituée à la technologie et qu'elle est très utilisée aujourd'hui avec une bonne communauté pour continuer à faire évoluer la techno. Et un frontend séparé également, la nouvelle technologie proposée est Angular, car elle se rapproche de la logique Java et est également toujours en constante évolution et maintenue. 
Enfin une base de données dédiée à l'application, la technologie n'est pas précisée mais j'opterais pour du PostgreSQL qui est pas mal dans l'air du temps. 

Enfin les dépôts backend et frontend seront totalement séparés pour permettre à l'équipe backend ou frontend de faire évoluer leurs parties sans impacter la partie de l'autre équipe

| Partie | Technologie |
|-|-|
| Frontend | Angular |
| Backend | Spring Java |
| BDD | PostgreSQL / MySQL |

## Question 3

## Organisation des équipes

Pour la répartition au sein de l'équipe avec une équipe qui s'occupe de la partie backend et une autre de la partie frontend

### Modification de l'existant 

Pour pouvoir modifier le projet dans l'architecture voulue, il faut dans un premier temps créer suffisamment de tests (unitaires, e2e, coverage...) pour ne pas risquer de casser le projet existant.
Une fois que les tests sont bien créés nous pouvons commencer à modifier le projet, avec une séparation du backend et du frontend pour que les deux soient indépendants. Ce qui offrira de la liberté pour les deux équipes pour faire évoluer l'application. 
Dans un second temps de modifier le backend pour pouvoir fournir une API REST avec idéalement un SWAGGER pour que l'équipe de développement front ait un travail simplifié et une technologie majoritairement utilisée de nos jours.
Dans un troisième temps, augmenter la qualité de la sécurité en remplacant les sessions par des solutions comme JWT par exemple.
Dans un quatrième temps de développer un frontend agréable et simple pour la navigation des utilisateurs.

### Évolution et maintenabilité de l'actuelle 

Pour permettre aux équipes de développer sereinement il faut avoir dans un premier temps, un suivi de projet clair sur les tâches urgentes à réaliser ainsi que de la direction du projet. 

Puis lors du développement d'une fonctionnalité, le développeur crée une branche sur la bonne version de l'application, commence à développer la fonctionnalité, teste cette fonctionnalité et adapte ou crée de nouveaux tests unitaires, fait évoluer le swagger si c'est l'équipe backend, fait évoluer la documentation du projet etc.

Quand le développeur a fini sa tâche, il propose une pull request dans la branche de développement et idéalement un autre développeur vérifie ce qui a été fait et propose ou non des modifications, il fait un review. 
Si cette pull request est acceptée, il teste sur le serveur de développement, puis sur le serveur de recette s'il y en a un. Puis si la fonctionnalité répond aux attentes et qu'aucun test automatisé n'est en échec alors la fonctionnalité peut être merge en production, avec idéalement un déploiement automatique

Pour les pipeline CICD (github actions/ gitlab ci) il faudrait avoir :

| Nom de la branche | Étapes de pipeline |
|---|---|
| master | Lint, tests des dépendances, build, unit tests, integration, E2E, scan des vulnérabilités, déploiement |
| develop | Lint, build, tests unitaires, déploiement |
| autre branche | Build, unit tests |

Chaque déploiement (serveur de prod ou serveur de test) est effectué si toutes les étapes précédentes sont validées 

## Question 4

### Les endpoints 

| Méthode | Endpoint | Rôle | Accès |
|---|---|---|---|
| GET | /api/menu-items | Consulter la carte | Public |
| GET | /api/menu-items/{id} | Détail d'un élément | Public |
| POST | /api/menu-items | Ajouter un élément | Admin |
| PUT | /api/menu-items/{id} | Modifier un élément | Admin |
| DELETE | /api/menu-items/{id} | Supprimer un élément | Admin |
| GET | /api/orders | Lister les commandes | Admin |
| GET | /api/orders/{id} | Détail d'une commande | Client / Admin |
| POST | /api/orders | Passer une commande | Client |
| PATCH | /api/orders/{id}/status | Changer le statut | Admin | 

### Sécurité

Tout les endpoints qui peuvent être utilisés par le public n'ont pas besoin de connexion, seulement potentiellement de préciser leurs numéro de table, mais cette option peut être directement incluse lors du scan du QR code, ou si une tablette est fournie.

Pour la connexion du restaurateur, je propose d'utiliser JWT token, et ce token sera vérifié à chaque appel de route admin, pour bien vérifier que les commandes ou les produits ne sont pas altérés par quelqu'un qui ne devrait pouvoir agir dessus

## Screen de l'applications

![alt text](image.png)