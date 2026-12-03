package fr.esir.omd.ci;

/** Une tâche à réaliser, avec un titre, une description et un état. */
public class Task {
  private String title;
  private String description;
  private boolean completed;

  /**
   * Crée une tâche.
   *
   * @param title titre de la tâche
   * @param description description de la tâche
   * @param completed {@code true} si la tâche est terminée
   */
  public Task(String title, String description, boolean completed) {
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  /** @return le titre de la tâche */
  public String getTitle() {
    return title;
  }

  /** @param title le nouveau titre */
  public void setTitle(String title) {
    this.title = title;
  }

  /** @return la description de la tâche */
  public String getDescription() {
    return description;
  }

  /** @param description la nouvelle description */
  public void setDescription_(String description) {
    this.description = description;
  }

  /** @return {@code true} si la tâche est terminée */
  public boolean isCompleted() {
    return completed;
  }

  /** @param completed le nouvel état de la tâche */
  public void setCompleted(boolean completed) {
    this.completed = completed;
  }

}
