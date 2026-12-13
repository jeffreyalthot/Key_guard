# AutoKey Guard 1.1.0
Android 6+; projet Java, SDK 35. Ouvrir dans Android Studio ou déposer le contenu de ce dossier à la racine d'un dépôt GitHub, puis Actions > APK Android > Run workflow > télécharger AutoKeyGuard-APK. Extraire et installer app-debug.apk. APK non compilé dans cet environnement.
Surveillance BLE et microphone en service de premier plan, notification permanente, arrêt manuel. Sirène au maximum autorisé pendant 10 secondes, restauration du volume, délai de 60 secondes entre alertes automatiques. Analyse acoustique expérimentale de sons aigus par énergie et différences d'échantillons; aucun enregistrement. Ce n'est pas un détecteur validé de clonage. Pas de portée garantie. Android peut interrompre le service; ne redémarre pas automatiquement après redémarrage ou arrêt forcé. Désactiver les restrictions de batterie si nécessaire. Ne pas confronter un tiers sur une alerte. Tester loin des oreilles.

## V1.2.0
Radio par défaut : BLE, découverte Bluetooth classique, résultats des points d’accès Wi-Fi 2,4/5/6 GHz. Micro facultatif, désactivé par défaut. Sirène automatique facultative, désactivée par défaut pour éviter les fausses accusations. Le Wi-Fi et Bluetooth classique affichent des compteurs uniquement, pas des preuves de clonage. Android limite les scans, notamment écran éteint. Aucun décodage radio brut, NFC/UWB non intégrés. Compilation et essais matériels non effectués.

## V1.3.0 — expérimentation Galaxy A16 5G / Blazer 2023
- Fenêtres BLE de cinq secondes, référence de 120 secondes, médiane et MAD avec seuil expérimental de 5.
- Comparaison des RSSI Wi-Fi 2,4 GHz de points d'accès connus, uniquement lors de nouveaux résultats de scan. Aucun accès au bruit RF brut.
- Les anomalies restent informatives. Sirène automatique verrouillée dans le service, test manuel conservé. Micro masqué et désactivé par défaut. Les anciennes fonctions restent dans le code.
- Pas de signature de copie validée, pas de localisation de personne, pas de données envoyées. Référence en RAM, perdue au redémarrage. Surveillance non garantie si Android tue le service.
- Compiler via GitHub Actions (workflow APK Android), récupérer AutoKeyGuard-APK, extraire et installer le fichier APK. Compilation Android et essais réels non réalisés ici.
