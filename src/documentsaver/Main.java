package documentsaver;

import documentsaver.context.Document;
import documentsaver.strategy.impl.PdfSaveStrategy;
import documentsaver.strategy.impl.TxtSaveStrategy;
import documentsaver.strategy.impl.HtmlSaveStrategy;

/**
 * Demonstration of Strategy pattern
 */
public class Main {
    public static void main(String[] args) {
        Document document = new Document("This is my document content.");

        System.out.println("=== STRATEGY PATTERN DEMONSTRATION ===\n");

        document.setSaveStrategy(new PdfSaveStrategy());
        document.saveAs("report.pdf");

        document.setSaveStrategy(new TxtSaveStrategy());
        document.saveAs("data.txt");

        document.setSaveStrategy(new HtmlSaveStrategy());
        document.saveAs("page.html");

        System.out.println("\n=== DEMONSTRATION COMPLETED ===");
    }
}