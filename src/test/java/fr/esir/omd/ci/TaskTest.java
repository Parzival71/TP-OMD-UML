package fr.esir.omd.ci;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tests unitaires de {@link Task}. */
public class TaskTest {

  @Test
  public void constructorSetsFields() {
    Task task = new Task("t", "d", false);
    assertEquals("t", task.getTitle());
    assertEquals("d", task.getDescription());
    assertFalse(task.isCompleted());
  }

  @Test
  public void settersUpdateFields() {
    Task task = new Task("t", "d", false);
    task.setTitle("t2");
    task.setDescription_("d2");
    task.setCompleted(true);
    assertEquals("t2", task.getTitle());
    assertEquals("d2", task.getDescription());
    assertTrue(task.isCompleted());
  }
}
