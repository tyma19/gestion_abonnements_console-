# Gestion des abonnements de transport (console Java)

## Structure
src/transport/
  Main.java                (menu console uniquement)
  model/                   Abonnement, AbonnementMensuel, AbonnementAnnuel, AbonnementEtudiant, Usager
  exception/               UsagerInexistantException, AbonnementDejaSouscritException, LimiteAbonnementException
  service/                 GestionAbonnements, GestionUsagers, GestionSouscriptions

## Compiler et exécuter (JDK 8 ou plus)

Linux / macOS :
    javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -cp out transport.Main

Windows (invite de commandes) :
    dir /s /b src\*.java > sources.txt
    javac -encoding UTF-8 -d out @sources.txt
    java -cp out transport.Main

Dans un IDE : importer le dossier src comme dossier source et lancer transport.Main.
