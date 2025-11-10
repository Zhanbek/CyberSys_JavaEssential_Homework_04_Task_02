package model;

public abstract class AbstractDocument {
    public String title;
    public String content;
    public AbstractDocument(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public abstract String toString();
}
