package documentsaver.strategy.impl;

import documentsaver.strategy.SaveStrategy;

public class HtmlSaveStrategy implements SaveStrategy {
    @Override
    public void save(String documentName, String content) {
        System.out.println("Saving document '" + documentName + "' in HTML format");
        System.out.println("   Content: " + content);
    }
}