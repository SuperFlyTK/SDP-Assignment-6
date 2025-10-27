package documentsaver.context;

import documentsaver.strategy.SaveStrategy;

/**
 * Document class (Context in Strategy pattern)
 */
public class Document {
    private String content;
    private SaveStrategy saveStrategy;

    public Document() {
    }

    public Document(String content) {
        this.content = content;
    }

    public void setSaveStrategy(SaveStrategy saveStrategy) {
        this.saveStrategy = saveStrategy;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void saveAs(String fileName) {
        if (saveStrategy == null) {
            System.out.println("Error: No save strategy selected!");
            return;
        }

        if (content == null || content.trim().isEmpty()) {
            System.out.println("Warning: Document is empty!");
        }

        saveStrategy.save(fileName, content);
    }
}