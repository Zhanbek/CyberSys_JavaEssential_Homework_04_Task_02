package model;

public class DocumentXML extends AbstractDocument {

    public DocumentXML(String title, String content) {
        super(title, content);
    }

    @Override
    public String toString() {
        return "DocumentXML{" +
                "content='" + content + '\'' +
                ", title='" + title + '\'' +
                '}';
    }
}
