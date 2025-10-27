package documentsaver.strategy.impl;

import documentsaver.strategy.SaveStrategy;

public class TxtSaveStrategy implements SaveStrategy {
    @Override
    public void save(String documentName, String content) {
        System.out.println("Saving document '" + documentName + "' in TXT format");
        System.out.println("   Content: " + content);
    }
}