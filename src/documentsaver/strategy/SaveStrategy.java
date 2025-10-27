package documentsaver.strategy;

public interface SaveStrategy {
    void save(String documentName, String content);
}