package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Gère la liste des tâches en mémoire. */
public class TaskManager {
  private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

  private List<Task> tasks;

  /** Crée un gestionnaire sans tâche. */
  public TaskManager() {
    tasks = new ArrayList<>();
    logger.debug("TaskManager initialisé");
  }

  /**
   * Ajoute une tâche à la liste.
   *
   * @param task la tâche à ajouter
   */
  public void addTask(Task task) {
    tasks.add(task);
    logger.info("Nouvelle tâche ajoutée : {}", task.getTitle());
  }

  /** @return la liste des tâches */
  public List<Task> getTasks() {
    logger.debug("Récupération de la liste des {} tâches", tasks.size());
    return tasks;
  }
}
