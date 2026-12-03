package fr.esir.omd.ci;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

/** Tests unitaires de {@link FileHandler}. */
public class FileHandlerTest {

  @Rule
  public TemporaryFolder folder = new TemporaryFolder();

  private final FileHandler handler = new FileHandler();
  private final List<Task> tasks = List.of(new Task("titre", "desc", false));

  @Test
  public void saveAsJsonWritesTitle() throws Exception {
    File out = folder.newFile("t.json");
    handler.saveAsJson(tasks, out.getPath());
    assertTrue(Files.readString(out.toPath()).contains("titre"));
  }

  @Test
  public void saveAsCsvWritesHeaderAndRow() throws Exception {
    File out = folder.newFile("t.csv");
    handler.saveAsCsv(tasks, out.getPath());
    String content = Files.readString(out.toPath());
    assertTrue(content.contains("Title,Description,Completed"));
    assertTrue(content.contains("titre,desc,false"));
  }

  @Test
  public void generatePdfCreatesNonEmptyFile() throws Exception {
    File out = folder.newFile("t.pdf");
    handler.generatePdf(tasks, out.getPath());
    assertTrue(out.length() > 0);
  }
}
