package fr.esir.omd.ci;

/**
 * Point d'entrée du jar exécutable.
 *
 * <p>Une classe qui n'étend pas {@code Application} est nécessaire pour lancer JavaFX depuis un jar
 * contenant toutes les dépendances (sinon : « JavaFX runtime components are missing »).
 */
public final class Launcher {

  private Launcher() {
  }

  /**
   * Lance l'application.
   *
   * @param args arguments de la ligne de commande
   */
  public static void main(String[] args) {
    App.main(args);
  }
}
