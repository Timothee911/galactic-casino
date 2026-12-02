# 🎰 Galactic Casino

Petit casino en un seul fichier HTML, jouable dans le navigateur, avec des **crédits virtuels**. Aucun argent réel n'est en jeu.

## Jeux
- 🚀 **Crash** : encaisse avant le crash, la courbe et le multiplicateur sont synchronisés
- 💣 **Mines** : grille 4×4 ou 5×5, jusqu'à 20 mines
- 🛸 **Canyon** : rochers, comètes et murs à brèche ; sur téléphone, on pilote au doigt et relâcher encaisse
- 🪙 **Pile ou face** : cote x1.94
- 🎲 **Dés** : choisis ton seuil et ta cote
- 🔵 **Plinko** : une bille, 8 rangées de clous, trois niveaux de risque
- 🎡 **Roue** : 20 cases, trois niveaux de risque
- 🃏 **Hi-Lo** : plus haut ou plus bas, enchaîne et encaisse
- 🎰 **Machine à sous** : trois rouleaux, jusqu'à x400
- 🔢 **Keno** : 1 à 5 numéros, 8 tirés sur 20
- 🗼 **Tour** : huit étages, quatre niveaux de difficulté
- ♠️ **Blackjack** : le donneur reste à 17, blackjack payé 3 pour 2, double possible
- 🎯 **Roulette** : européenne, plusieurs paris à la fois (pleins, couleurs, parité, moitiés, douzaines)
- 🏁 **Course** : cinq vaisseaux, cinq cotes

Mise minimum : **10 crédits**. **Max** mise tout le solde (avec confirmation), **Espace** ou Entrée lance la partie sur ordinateur. Plinko, Dés, Machine à sous et Roue ont un **mode auto** (10 à 100 parties, limite de perte en option). Chaque jeu affiche tes 10 dernières manches.

## Progression
- **Niveaux** : chaque crédit misé rapporte 1 XP, chaque niveau rapporte des crédits.
- **19 succès**, dont certains débloquent des objets rares impossibles à acheter.
- **3 défis du jour**, renouvelés chaque jour à minuit.
- **Roue bonus du jour** : jusqu'à 1 000 crédits, une fois toutes les 20 h.
- **Classement** des joueurs connectés avec un compte Tim-dev (plus gros gain, multiplicateur, niveau, succès).

## Boutique
Thèmes (dont Néon et Rétro), badges, vaisseaux pour Canyon, animations de victoire, sons (Arcade 8 bits, Cristal) et Boost VIP (+5 % de gains).

## Applis à télécharger
- **Android** : [GalacticCasino.apk](https://github.com/Timothee911/galactic-casino/releases/latest/download/GalacticCasino.apk). Ouvre le fichier et autorise l'installation depuis cette source.
- **Windows** : [GalacticCasino-Setup.exe](https://github.com/Timothee911/galactic-casino/releases/latest/download/GalacticCasino-Setup.exe).
- **iPhone** : ouvre le jeu dans Safari, Partager, puis « Sur l'écran d'accueil ».

Les applis ouvrent la version en ligne (toujours à jour, compte Tim-dev compris) et basculent sur une copie intégrée sans internet. GitHub les reconstruit à chaque modification du jeu (`.github/workflows/app.yml`) et les publie dans la release `app-latest`. Code : `android/` (WebView) et `desktop/` (Electron).

Signature Android : sans clé secrète, l'APK est signé avec une clé de test, et il faut désinstaller l'ancienne version avant d'installer une mise à jour. Pour des mises à jour par-dessus, ajoute dans les secrets du dépôt `ANDROID_KEYSTORE_B64` (la clé en base64, alias `galactic`) et `ANDROID_KEYSTORE_PASSWORD`.

## Admin
Une page admin protégée par un code permet d'ajuster le solde et la boutique. Le code est vérifié côté navigateur (hash SHA-256) : c'est pratique pour un jeu local, pas une vraie sécurité.

## Lancer le projet
Ouvre simplement `index.html` dans ton navigateur, ou active GitHub Pages sur la branche `main`.

## Données
En invité, rien n'est conservé : tout repart de zéro au rafraîchissement. Connecté avec ton compte Tim-dev, le solde, les achats et les stats sont sauvegardés en ligne.
