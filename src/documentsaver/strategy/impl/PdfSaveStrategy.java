package documentsaver.strategy.impl;

import documentsaver.strategy.SaveStrategy;

public class PdfSaveStrategy implements SaveStrategy {
    @Override
    public void save(String documentName, String content) {
        System.out.println("Saving document '" + documentName + "' in PDF format");
        System.out.println("   Content: " + content);
    }
}