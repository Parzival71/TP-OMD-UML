package fr.esir.omd.ci;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tests unitaires de {@link TaskManager}. */
public class TaskManagerTest {

  @Test
  public void newManagerHasNoTask() {
    assertTrue(new TaskManager().getTasks().isEmpty());
  }

  @Test
  public void addTaskStoresTask() {
    TaskManager manager = new TaskManager();
    Task task = new Task("titre", "desc", false);
    manager.addTask(task);
    assertEquals(1, manager.getTasks().size());
    assertSame(task, manager.getTasks().get(0));
  }
}
