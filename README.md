# Observer Design Pattern --- Practical Activity

Cette activité pratique m'a permis de bien comprendre **le design
pattern Observer** en Java.

## ✅ Ce que j'ai appris

-   Le pattern **Observer** permet de notifier automatiquement plusieurs
    objets (Observers) lorsqu'un autre objet (Observable / Subject)
    change d'état.
-   Dans ce code, l'implémentation utilise **la méthode Push**,
    c'est‑à‑dire que l'Observable envoie directement la nouvelle valeur
    `state` dans `update(state)`.

### 🔄 Push vs Pull

 
  **Push**                    L'Observable pousse la nouvelle valeur vers
                              les observers (ce que fait notre code).

  **Pull**                    L'Observer ne reçoit pas la valeur. Il
                              reçoit juste une notification, et va
                              appeler lui‑même `observable.getState()`
                              pour récupérer l'information.


## ✅ Diagramme UML

Le diagramme a été généré automatiquement à partir du code dans IntelliJ
IDEA.

<img width="806" height="536" alt="Capture d&#39;écran 2025-11-10 211556" src="https://github.com/user-attachments/assets/5a7bb1c0-2079-42d2-a441-677129d90bfa" />


## ✅ Contenu du projet

Vous trouverez dans ce projet :

-   `Observable.java` --- Interface du sujet observé\
-   `ObservableImpl.java` --- Implémentation qui gère la liste
    d'observers\
-   `Observer.java` --- Interface des observateurs\
-   `ObserverImpl1.java` et `ObserverImpl2.java` --- Deux observers
    différents\
-   `Test.java` --- Exemple d'exécution pour voir les notifications

## ✅ Résultat de l'exécution

Quand l'état change dans l'Observable :

-   Tous les observers inscrits reçoivent automatiquement la nouvelle
    valeur.
-   Si on retire un observer, il ne reçoit plus les notifications
    suivantes.

## 🎯 Conclusion

Cette activité m'a permis de comprendre clairement :

-   Comment fonctionne le pattern Observer.
-   Comment utiliser le **Push Model**.
-   Comment serait le **Pull Model**.
-   Comment organiser proprement les interfaces et les implémentations.

Ce design pattern est très utile dans les systèmes réactifs, UI,
événements, et les architectures loosely‑coupled.
