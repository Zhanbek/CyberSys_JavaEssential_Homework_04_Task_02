package model;

public class DocumentTXT extends AbstractDocument {

    public DocumentTXT(String title, String content) {
        super(title, content);
    }

    @Override
    public String toString() {
        return "DocumentTXT{" +
                "content='" + content + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
