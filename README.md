# TP 2 — Tests — Khabot

Projet Java Maven, à ouvrir séparément du projet Web. Chaque exercice possède une méthode `main`.

| Fichier | Exercice |
| --- | --- |
| `Test1.java` | Appels simples, heure et questions sur le nom, sans mémoire |
| `Test2Couts.java` | Tokens et coût théorique de la requête |
| `Test3Traducteur.java` | Traduction avec un puis deux paramètres de template |
| `Test4Embeddings.java` | Similarité de six couples de phrases |
| `Test5Rag1.java` | RAG avec `infos.txt` |
| `Test6Rag2.java` | Conversation avec le support `ml.pdf` |
| `Test7Outils.java` | Conversation avec les outils météo et géocodage |
| `TestMeteo.java` | Appel direct à l'outil météo |
| `AssistantMeteo.java` | Interface utilisée par le service IA |
| `outil/meteo/MeteoTool.java` | Code des deux outils, repris du sujet et annoté |

Les classes sont sous `src/main/java/ma/emsi/khabot/tp2/`. Les réponses du bonus sont dans le brouillon d'email, séparé du dépôt.

## Exécution

Ouvrir `pom.xml` dans IntelliJ avec Java 25, synchroniser Maven et renseigner `GEMINI_KEY` dans l'environnement de la configuration d'exécution. Ne pas écrire la clé dans le code.

Lancer la classe de l'exercice. Pour les tests 5 et 6, choisir le dossier contenant `pom.xml`, `infos.txt` et `ml.pdf` comme répertoire de travail. Taper `fin` pour quitter les conversations.

Le modèle local BGE et sa dépendance sont conservés en commentaire après le passage à Easy RAG, comme demandé dans le sujet. Le test 4 utilise le modèle Google pour les embeddings. Les tests 5 et 6 utilisent le modèle d'embeddings local choisi par défaut par Easy RAG.

## Historique et aide reçue

L'utilisation de l'IA et les vérifications automatisées sont déclarées dans [IA.md](IA.md). Plusieurs fichiers étaient déjà préparés lorsque les commits ont été enregistrés ; leurs intervalles ne mesurent pas le temps personnel passé à développer ou à comprendre le code.

Enregistrer ou mettre de côté le travail en cours avant de changer de commit. Pour consulter le commit précédent :

```sh
git log --oneline
git switch --detach HEAD~1
```

Pour revenir à la branche de travail :

```sh
git switch main
```

`git restore` remet des fichiers dans un état choisi ; il ne place pas `HEAD` sur un autre commit. Les commandes ci-dessus sont des instructions de consultation, pas le compte rendu d'une manipulation personnelle.
