package model;

public class DocumentDoc extends AbstractDocument {

    public DocumentDoc(String title, String content) {
        super(title, content);
    }

    @Override
    public String toString() {
        return "DocumentDoc{" +
                "content='" + content + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
