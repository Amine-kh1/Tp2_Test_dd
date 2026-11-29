# Utilisation de l'IA — TP 2 Tests — Khabot

**Brouillon : propositions d'apprentissages à relire et à valider avant remise.**

J'ai utilisé une IA pour écrire et adapter le code, réaliser les essais, préparer les commits et le brouillon d'email. Voici deux points techniques abordés pendant cette préparation. Le code était déjà préparé avant sa publication par étapes.

## 1. Choix du modèle d'embeddings

- **Problème rencontré :** configurer le modèle Google pour comparer des phrases en français et conserver le modèle local utilisé dans l'exercice.
- **Raison de l'utilisation de l'IA :** j'ai demandé une aide pour préparer cette partie à partir du sujet et vérifier les résultats.
- **Prompt utilisé — demande générale de préparation :** « voila le TP 2 fais la meme chose sans push dans github: http://richard.grin.free.fr/emsi/rabat-ia/tp/tp2-langchain4j/index.html »
- **Réponse de l'IA — extrait du code fourni :** `.modelName("gemini-embedding-001")` et `.taskType(TaskTypeEnum.SEMANTIC_SIMILARITY)`. L'assistant a testé les deux modèles. Le code final garde BGE en commentaire.
- **Ce que j'ai appris — proposition à valider :** j'ai compris qu'un embedding représente une phrase par un vecteur. La similarité cosinus compare ces vecteurs, et le résultat dépend du modèle.

## 2. Enchaînement des outils météo

- **Problème rencontré :** faire utiliser le géocodage puis la météo dans une conversation. Un essai prolongé a renvoyé une erreur HTTP 400.
- **Raison de l'utilisation de l'IA :** j'ai demandé de terminer les vérifications des appels aux outils et de leurs résultats.
- **Prompt utilisé — reprise des vérifications :** « Termine »
- **Réponse de l'IA — extrait du code fourni :** `.chatMemory(MessageWindowChatMemory.withMaxMessages(20))` et `.tools(new MeteoTool())`. Les essais courts ont réussi ; l'erreur de la conversation prolongée reste signalée dans le brouillon d'email.
- **Ce que j'ai appris — proposition à valider :** j'ai compris que le géocodage donne les coordonnées d'une ville, puis que l'outil météo les utilise. `@Tool` et `@P` décrivent les outils et leurs paramètres au modèle.
