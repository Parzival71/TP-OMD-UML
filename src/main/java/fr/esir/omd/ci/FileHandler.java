package fr.esir.omd.ci;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

/** Enregistre des tâches aux formats JSON, CSV et PDF. */
public class FileHandler {
  private static final Logger logger = LoggerFactory.getLogger(FileHandler.class);

  /**
   * Enregistre les tâches au format JSON.
   *
   * @param tasks les tâches
   * @param filePath le fichier de sortie
   * @throws IOException en cas d'erreur d'écriture
   */
  public void saveAsJson(List<Task> tasks, String filePath) throws IOException {
    logger.debug("Sauvegarde de {} tâche(s) en JSON dans {}", tasks.size(), filePath);
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    try (FileWriter writer = new FileWriter(filePath)) {
      gson.toJson(tasks, writer);
    }
    logger.info("Fichier JSON écrit : {}", filePath);
  }

  /**
   * Enregistre les tâches au format CSV.
   *
   * @param tasks les tâches
   * @param filePath le fichier de sortie
   * @throws IOException en cas d'erreur d'écriture
   */
  public void saveAsCsv(List<Task> tasks, String filePath) throws IOException {
    logger.debug("Sauvegarde de {} tâche(s) en CSV dans {}", tasks.size(), filePath);
    try (CSVPrinter printer = new CSVPrinter(new FileWriter(filePath), CSVFormat.DEFAULT.builder().setHeader("Title", "Description", "Completed").build())) {
      for (Task task : tasks) {
        printer.printRecord(task.getTitle(), task.getDescription(), task.isCompleted());
      }
    }
    logger.info("Fichier CSV écrit : {}", filePath);
  }

  /**
   * Génère un PDF listant les tâches.
   *
   * @param tasks les tâches
   * @param filePath le fichier de sortie
   * @throws DocumentException en cas d'erreur de génération du PDF
   * @throws IOException en cas d'erreur d'écriture
   */
  public void generatePdf(List<Task> tasks, String filePath) throws DocumentException, IOException {
    logger.debug("Génération du PDF de {} tâche(s) dans {}", tasks.size(), filePath);
    Document document = new Document();
    PdfWriter.getInstance(document, new FileOutputStream(filePath));
    document.open();
    for (Task task : tasks) {
      document.add(new Paragraph("Title: " + task.getTitle()));
      document.add(new Paragraph("Description: " + task.getDescription()));
      document.add(new Paragraph("Completed: " + task.isCompleted()));
      document.add(new Paragraph("\n"));
    }
    document.close();
    logger.info("Fichier PDF généré : {}", filePath);
  }
}
