# Utilisation de l'IA — TP 2 Tests — Khabot

**Brouillon : proposition d'apprentissage à relire et à valider avant remise.**

J'ai utilisé une IA pour écrire et adapter le code, réaliser les essais, préparer les commits et le brouillon d'email. Le code était déjà préparé avant sa publication par étapes.

## 1. Enchaînement des outils météo

### Problème rencontré

Faire utiliser le géocodage puis la météo dans une conversation. Un essai prolongé a renvoyé une erreur HTTP 400.

### Raison de l'utilisation de l'IA

J'ai demandé de l'aide pour terminer les vérifications des appels aux outils et de leurs résultats.

### Prompt utilisé

> Termine

### Réponse de l'IA

Extrait du code fourni :

```java
.chatMemory(MessageWindowChatMemory.withMaxMessages(20))
.tools(new MeteoTool())
```

Les essais courts ont réussi. L'erreur de la conversation prolongée reste signalée dans le brouillon d'email.

### Ce que j'ai appris — proposition à valider

J'ai compris que le géocodage donne les coordonnées d'une ville, puis que l'outil météo les utilise. `@Tool` et `@P` décrivent les outils et leurs paramètres au modèle.
